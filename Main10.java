
interface MediaPlayer {
    void play();
    void pause();
    void stop();
}

class AudioPlayer implements MediaPlayer {
    String status = "Stopped";

    public void play() {
        status = "Playing";
        System.out.println("Audio is playing...");
    }

    public void pause() {
        if (status.equals("Playing")) {
            status = "Paused";
            System.out.println("Audio is paused.");
        } else {
            System.out.println("Audio is not playing.");
        }
    }

    public void stop() {
        status = "Stopped";
        System.out.println("Audio is stopped.");
    }

    public void displayStatus() {
        System.out.println("Audio Status: " + status);
    }
}

class VideoPlayer implements MediaPlayer {
    String status = "Stopped";

    public void play() {
        status = "Playing";
        System.out.println("Video is playing...");
    }

    public void pause() {
        if (status.equals("Playing")) {
            status = "Paused";
            System.out.println("Video is paused.");
        } else {
            System.out.println("Video is not playing.");
        }
    }

    public void stop() {
        status = "Stopped";
        System.out.println("Video is stopped.");
    }

    public void displayStatus() {
        System.out.println("Video Status: " + status);
    }
}

class OnlineStreamingPlayer implements MediaPlayer {
    String status = "Stopped";

    public void play() {
        status = "Playing";
        System.out.println("Online streaming has started...");
    }

    public void pause() {
        if (status.equals("Playing")) {
            status = "Paused";
            System.out.println("Online streaming is paused.");
        } else {
            System.out.println("Streaming is not playing.");
        }
    }

    public void stop() {
        status = "Stopped";
        System.out.println("Online streaming has stopped.");
    }

    public void displayStatus() {
        System.out.println("Streaming Status: " + status);
    }
}

public class Main10 {
    public static void main(String[] args) {

        MediaPlayer player;

        AudioPlayer audio = new AudioPlayer();
        player = audio;
        player.play();
        player.pause();
        audio.displayStatus();
        player.stop();

        System.out.println();

        VideoPlayer video = new VideoPlayer();
        player = video;
        player.play();
        player.pause();
        video.displayStatus();
        player.stop();

        System.out.println();

        OnlineStreamingPlayer online = new OnlineStreamingPlayer();
        player = online;
        player.play();
        player.pause();
        online.displayStatus();
        player.stop();
    }
}
