// default package

import android.media.MediaExtractor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.camera.Size;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zk8 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ PhotoViewer d;

    public zk8(PhotoViewer photoViewer, String str, long j, int i) {
        this.d = photoViewer;
        this.a = str;
        this.b = j;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d.H8 == this) {
            int B = MediaController.B(this.a);
            int[] iArr = new int[11];
            AnimatedFileNative.d(this.a, iArr, this.b);
            boolean z = false;
            this.d.u8 = (iArr[0] == 0 || ((iArr[10] != 0) && iArr[9] == 0)) ? false : true;
            PhotoViewer photoViewer = this.d;
            if (B == -1) {
                B = iArr[3];
            }
            photoViewer.q8 = B;
            photoViewer.r8 = B;
            if (this.d.u8) {
                PhotoViewer photoViewer2 = this.d;
                int i = iArr[1];
                photoViewer2.m8 = i;
                photoViewer2.o8 = i;
                PhotoViewer photoViewer3 = this.d;
                int i2 = iArr[2];
                photoViewer3.n8 = i2;
                photoViewer3.p8 = i2;
                PhotoViewer photoViewer4 = this.d;
                int max = Math.max(photoViewer4.m8, this.d.n8);
                if (max > 1280) {
                    photoViewer4.j8 = 4;
                } else if (max > 854) {
                    photoViewer4.j8 = 3;
                } else if (max > 640) {
                    photoViewer4.j8 = 2;
                } else {
                    photoViewer4.j8 = 1;
                }
                PhotoViewer photoViewer5 = this.d;
                int i3 = this.c;
                if (i3 == -1) {
                    i3 = photoViewer5.F1();
                }
                photoViewer5.i8 = i3;
                PhotoViewer photoViewer6 = this.d;
                if (photoViewer6.q8 != 0 && photoViewer6.g2 != 1) {
                    Size h = photoViewer6.h();
                    if (h.getWidth() == photoViewer6.m8 && h.getHeight() == photoViewer6.n8) {
                        MediaController.q(h.getWidth(), h.getHeight(), photoViewer6.r8, false);
                    } else {
                        MediaController.q(h.getWidth(), h.getHeight(), MediaController.O(photoViewer6.n8, photoViewer6.m8, photoViewer6.r8, h.getHeight(), h.getWidth()), false);
                    }
                }
                PhotoViewer photoViewer7 = this.d;
                String str = this.a;
                MediaExtractor mediaExtractor = new MediaExtractor();
                try {
                    try {
                        mediaExtractor.setDataSource(str);
                        int r = MediaController.r(mediaExtractor, false);
                        if (r >= 0) {
                            if (mediaExtractor.getTrackFormat(r).getString("mime").equals("video/avc")) {
                                z = true;
                            }
                        }
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                    mediaExtractor.release();
                    photoViewer7.v8 = z;
                } catch (Throwable th) {
                    mediaExtractor.release();
                    throw th;
                }
            }
            if (this.d.H8 != this) {
                return;
            }
            nm.h3(new o28((Object) this, (Object) this, (Object) iArr, (byte) 16));
        }
    }
}
