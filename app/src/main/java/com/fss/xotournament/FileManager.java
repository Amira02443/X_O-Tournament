package com.fss.xotournament;

import android.content.Context;
import android.util.Log;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;


/**
 * Gestionnaire de fichiers pour la sauvegarde et la récupération
 * des données du tournoi via sérialisation
 */
public class FileManager {
    private static final String TAG = "FileManager";
    private static final String FILE_NAME = "tournament_data.dat";

    private Context context;

    public FileManager(Context context) {
        this.context = context;
    }

    /**
     * Sauvegarde les données du tournoi dans un fichier interne
     * @param data Les données du tournoi à sauvegarder
     * @return true si la sauvegarde a réussi, false sinon
     */
    public boolean saveTournament(TournamentData data) {
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            fos = context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE);
            oos = new ObjectOutputStream(fos);
            oos.writeObject(data);

            Log.d(TAG, "Tournoi sauvegardé avec succès: " + data.toString());
            return true;

        } catch (IOException e) {
            Log.e(TAG, "Erreur lors de la sauvegarde du tournoi", e);
            return false;

        } finally {
            try {
                if (oos != null) oos.close();
                if (fos != null) fos.close();
            } catch (IOException e) {
                Log.e(TAG, "Erreur lors de la fermeture des flux", e);
            }
        }
    }

    /**
     * Récupère les données du dernier tournoi sauvegardé
     * @return Les données du tournoi, ou null si aucun fichier n'existe
     */
    public TournamentData loadTournament() {
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = context.openFileInput(FILE_NAME);
            ois = new ObjectInputStream(fis);
            TournamentData data = (TournamentData) ois.readObject();

            Log.d(TAG, "Tournoi chargé avec succès: " + data.toString());
            return data;

        } catch (IOException e) {
            Log.w(TAG, "Aucun fichier de tournoi trouvé ou erreur de lecture", e);
            return null;

        } catch (ClassNotFoundException e) {
            Log.e(TAG, "Erreur lors de la désérialisation", e);
            return null;

        } finally {
            try {
                if (ois != null) ois.close();
                if (fis != null) fis.close();
            } catch (IOException e) {
                Log.e(TAG, "Erreur lors de la fermeture des flux", e);
            }
        }
    }

    /**
     * Vérifie si un fichier de tournoi existe
     * @return true si le fichier existe, false sinon
     */
    public boolean tournamentExists() {
        String[] files = context.fileList();
        for (String file : files) {
            if (file.equals(FILE_NAME)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Supprime le fichier de tournoi sauvegardé
     * @return true si la suppression a réussi, false sinon
     */
    public boolean deleteTournament() {
        boolean deleted = context.deleteFile(FILE_NAME);
        if (deleted) {
            Log.d(TAG, "Fichier de tournoi supprimé");
        } else {
            Log.w(TAG, "Impossible de supprimer le fichier de tournoi");
        }
        return deleted;
    }
}
