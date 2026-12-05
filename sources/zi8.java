// default package

import android.media.MediaExtractor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.camera.Size;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zi8 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ PhotoViewer d;

    public zi8(PhotoViewer photoViewer, String str, long j, int i) {
        this.d = photoViewer;
        this.a = str;
        this.b = j;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d.D8 == this) {
            int C = MediaController.C(this.a);
            int[] iArr = new int[11];
            AnimatedFileNative.d(this.a, iArr, this.b);
            boolean z = false;
            this.d.q8 = (iArr[0] == 0 || ((iArr[10] != 0) && iArr[9] == 0)) ? false : true;
            PhotoViewer photoViewer = this.d;
            if (C == -1) {
                C = iArr[3];
            }
            photoViewer.m8 = C;
            photoViewer.n8 = C;
            if (this.d.q8) {
                PhotoViewer photoViewer2 = this.d;
                int i = iArr[1];
                photoViewer2.i8 = i;
                photoViewer2.k8 = i;
                PhotoViewer photoViewer3 = this.d;
                int i2 = iArr[2];
                photoViewer3.j8 = i2;
                photoViewer3.l8 = i2;
                PhotoViewer photoViewer4 = this.d;
                int max = Math.max(photoViewer4.i8, this.d.j8);
                if (max > 1280) {
                    photoViewer4.f8 = 4;
                } else if (max > 854) {
                    photoViewer4.f8 = 3;
                } else if (max > 640) {
                    photoViewer4.f8 = 2;
                } else {
                    photoViewer4.f8 = 1;
                }
                PhotoViewer photoViewer5 = this.d;
                int i3 = this.c;
                if (i3 == -1) {
                    i3 = photoViewer5.E1();
                }
                photoViewer5.e8 = i3;
                PhotoViewer photoViewer6 = this.d;
                if (photoViewer6.m8 != 0 && photoViewer6.d2 != 1) {
                    Size i4 = photoViewer6.i();
                    if (i4.getWidth() == photoViewer6.i8 && i4.getHeight() == photoViewer6.j8) {
                        MediaController.s(i4.getWidth(), i4.getHeight(), photoViewer6.n8, false);
                    } else {
                        MediaController.s(i4.getWidth(), i4.getHeight(), MediaController.T(photoViewer6.j8, photoViewer6.i8, photoViewer6.n8, i4.getHeight(), i4.getWidth()), false);
                    }
                }
                PhotoViewer photoViewer7 = this.d;
                String str = this.a;
                MediaExtractor mediaExtractor = new MediaExtractor();
                try {
                    try {
                        mediaExtractor.setDataSource(str);
                        int t = MediaController.t(mediaExtractor, false);
                        if (t >= 0) {
                            if (mediaExtractor.getTrackFormat(t).getString("mime").equals("video/avc")) {
                                z = true;
                            }
                        }
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                    mediaExtractor.release();
                    photoViewer7.r8 = z;
                } catch (Throwable th) {
                    mediaExtractor.release();
                    throw th;
                }
            }
            if (this.d.D8 != this) {
                return;
            }
            pl.e3(new bc8(this, this, iArr, (byte) 7));
        }
    }
}
