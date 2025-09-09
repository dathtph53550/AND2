package com.example.nes24_final.FragmentCon;

import android.content.Intent;
import android.graphics.Insets;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.example.nes24_final.MyServiceThien;
import com.example.nes24_final.R;

public class FragThien extends Fragment {

    private VideoView videoView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_thien, container, false);
        videoView = view.findViewById(R.id.videoView);

        // Đường dẫn đến video, có thể là URL hoặc URI của video trong thiết bị
        Uri videoUri = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + R.raw.yogaaa);
        videoView.setVideoURI(videoUri);

        // Tạo MediaController để điều khiển phát video
        MediaController mediaController = new MediaController(getContext());
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        // Bắt đầu phát video
        videoView.start();

        return view;
    }

    @Override
    public void onPause() {
        super.onPause();
        // Dừng video khi Fragment bị tạm dừng
        if (videoView != null && videoView.isPlaying()) {
            videoView.pause();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        // Phát lại video khi Fragment tiếp tục
        if (videoView != null) {
            videoView.start();
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        // Giải phóng VideoView khi Fragment bị hủy
        if (videoView != null) {
            videoView.stopPlayback();
        }
    }
}
