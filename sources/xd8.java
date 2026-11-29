// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ xd8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        xe8 xe8Var;
        Bitmap bitmap;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                if (photoViewer.l3 && photoViewer.P3 && !a.x) {
                    r7 r7Var = this.b.p0;
                    if (r7Var == null || !r7Var.y()) {
                        r7 r7Var2 = this.b.q0;
                        if (r7Var2 == null || !r7Var2.y()) {
                            se8 se8Var = this.b.U1;
                            if (se8Var == null || se8Var.getScrollY() == 0) {
                                ej1 ej1Var = this.b.Y0;
                                if (ej1Var == null || ej1Var.getVisibility() != 0) {
                                    PhotoViewer photoViewer2 = PhotoViewer.l9;
                                    PhotoViewer photoViewer3 = this.b;
                                    if (photoViewer2 != photoViewer3) {
                                        photoViewer3.t2(false, true);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                PhotoViewer photoViewer4 = this.b;
                if (photoViewer4.G2 != null || ((xe8Var = photoViewer4.g0) != null && xe8Var.y)) {
                    if (!photoViewer4.s1) {
                        float m0 = photoViewer4.m0() / this.b.z0();
                        if (this.b.g5) {
                            f = 1.0f;
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.b.S3) >= 500) {
                                PhotoViewer photoViewer5 = this.b;
                                xe8 xe8Var2 = photoViewer5.g0;
                                if (xe8Var2 != null && xe8Var2.y) {
                                    f = xe8Var2.getBufferedPosition();
                                } else if (photoViewer5.Q3) {
                                    ad4 G = ad4.G(photoViewer5.U);
                                    PhotoViewer photoViewer6 = this.b;
                                    float f2 = photoViewer6.a3;
                                    if (f2 == 0.0f) {
                                        f2 = m0;
                                    }
                                    f = G.t(photoViewer6.b5[0], f2);
                                } else {
                                    f = 1.0f;
                                }
                                this.b.S3 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        PhotoViewer photoViewer7 = this.b;
                        if (photoViewer7.H8 || photoViewer7.X7.getVisibility() != 0) {
                            PhotoViewer photoViewer8 = this.b;
                            if (photoViewer8.a3 == 0.0f) {
                                sc2 sc2Var = photoViewer8.a4;
                                if (sc2Var.rewindCount == 0 || (!sc2Var.rewindByBackSeek && !photoViewer8.c4.rewindByBackSeek)) {
                                    photoViewer8.q3.h(false, m0);
                                }
                            }
                            if (f != -1.0f) {
                                this.b.q3.f(f);
                                this.b.W8 = f;
                            }
                        } else {
                            float rightProgress = this.b.Y7.getRightProgress();
                            PhotoViewer photoViewer9 = this.b;
                            if (m0 >= rightProgress) {
                                photoViewer9.H2 = false;
                                photoViewer9.p1();
                                this.b.q3.h(false, 0.0f);
                                this.b.C1((int) (r1.Y7.getLeftProgress() * this.b.z0()));
                                this.b.f0.invalidate();
                            } else {
                                float leftProgress = m0 - photoViewer9.Y7.getLeftProgress();
                                if (leftProgress < 0.0f) {
                                    leftProgress = 0.0f;
                                }
                                m0 = leftProgress / (this.b.Y7.getRightProgress() - this.b.Y7.getLeftProgress());
                                if (m0 > 1.0f) {
                                    m0 = 1.0f;
                                }
                                this.b.q3.h(false, m0);
                            }
                        }
                        this.b.r3.invalidate();
                        if (this.b.b3 != null && m0 >= 0.0f) {
                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                            PhotoViewer photoViewer10 = this.b;
                            if (elapsedRealtime2 - photoViewer10.d3 >= 1000) {
                                String str = photoViewer10.b3;
                                photoViewer10.d3 = SystemClock.elapsedRealtime();
                                s67 s67Var = this.b.S4;
                                if (s67Var != null) {
                                    s67Var.l3 = Float.valueOf(m0);
                                }
                                Utilities.e.c(new zp6(str, m0, (byte) 1));
                            }
                        }
                        this.b.Q2();
                    } else if (!photoViewer4.Y7.r) {
                        float m02 = photoViewer4.m0() / this.b.z0();
                        PhotoViewer photoViewer11 = this.b;
                        if (photoViewer11.H8 || (photoViewer11.t4 == 0 && photoViewer11.X7.getVisibility() != 0)) {
                            PhotoViewer photoViewer12 = this.b;
                            if (photoViewer12.d2 != 1) {
                                photoViewer12.Y7.setProgress(m02);
                            }
                        } else {
                            float rightProgress2 = this.b.Y7.getRightProgress();
                            vd8 vd8Var = this.b.Y7;
                            if (m02 >= rightProgress2) {
                                vd8Var.setProgress(vd8Var.getLeftProgress());
                                this.b.G2.o0((int) (r0.Y7.getLeftProgress() * this.b.z0()));
                                PhotoViewer photoViewer13 = this.b;
                                photoViewer13.H2 = false;
                                photoViewer13.m();
                                PhotoViewer photoViewer14 = this.b;
                                if (photoViewer14.r || photoViewer14.d2 == 1 || photoViewer14.t4 != 0 || photoViewer14.n6 > 0) {
                                    photoViewer14.r1();
                                } else {
                                    photoViewer14.p1();
                                }
                                this.b.f0.invalidate();
                            } else {
                                vd8Var.setProgress(m02);
                            }
                        }
                        this.b.Q2();
                    }
                }
                jf8 jf8Var = this.b.F2;
                if (jf8Var != null) {
                    int i = jf8.r;
                    jf8Var.a();
                }
                PhotoViewer photoViewer15 = this.b;
                if (photoViewer15.P3) {
                    hm.d3(photoViewer15.h4, 17L);
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer16 = this.b;
                xg8 a = nd3.b().a();
                if (a != null && a != photoViewer16.V8) {
                    a.b();
                    hm.d3(this, 250L);
                    break;
                } else {
                    photoViewer16.L3 = false;
                    Bitmap bitmap2 = photoViewer16.C3;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        photoViewer16.C3 = null;
                    }
                    photoViewer16.F3 = true;
                    try {
                    } catch (Throwable th) {
                        Bitmap bitmap3 = photoViewer16.C3;
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                            photoViewer16.C3 = null;
                        }
                        fd4.g(th, true);
                    }
                    if (photoViewer16.E2) {
                        Drawable drawable = photoViewer16.x3.getDrawable();
                        if (drawable instanceof BitmapDrawable) {
                            Bitmap bitmap4 = ((BitmapDrawable) drawable).getBitmap();
                            photoViewer16.C3 = bitmap4;
                            if (bitmap4 != null) {
                                ImageView imageView = photoViewer16.x3;
                                if (imageView != null) {
                                    imageView.setVisibility(0);
                                    photoViewer16.x3.setImageBitmap(photoViewer16.C3);
                                }
                                bitmap = photoViewer16.C3;
                            }
                        }
                        bitmap = null;
                    } else {
                        int width = photoViewer16.C2.getWidth();
                        int height = photoViewer16.C2.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a2 = nd1.a(width, height);
                        photoViewer16.C3 = a2;
                        photoViewer16.C2.getBitmap(a2);
                        if (photoViewer16.C3 != null) {
                            ImageView imageView2 = photoViewer16.x3;
                            if (imageView2 != null) {
                                imageView2.setVisibility(0);
                                photoViewer16.x3.setImageBitmap(photoViewer16.C3);
                            }
                            bitmap = photoViewer16.C3;
                        }
                        bitmap = null;
                    }
                    photoViewer16.J3 = true;
                    photoViewer16.V();
                    photoViewer16.w3 = photoViewer16.V8.i(photoViewer16.E, bitmap, !photoViewer16.K3);
                    photoViewer16.K3 = true;
                    if (!photoViewer16.E2) {
                        photoViewer16.C3 = null;
                        photoViewer16.G2.z0(null);
                        ne8 ne8Var = photoViewer16.z2;
                        if (ne8Var != null) {
                            ne8Var.removeView(photoViewer16.C2);
                            photoViewer16.z2.removeView(photoViewer16.D2);
                        }
                        photoViewer16.G2.z0(photoViewer16.w3);
                        photoViewer16.F3 = false;
                        photoViewer16.q(true);
                        break;
                    } else {
                        ne8 ne8Var2 = photoViewer16.z2;
                        if (ne8Var2 != null) {
                            ne8Var2.removeView(photoViewer16.C2);
                            photoViewer16.z2.removeView(photoViewer16.D2);
                        }
                        photoViewer16.G2.y0(null);
                        photoViewer16.G2.z0(null);
                        photoViewer16.G2.g0();
                        photoViewer16.G2.z0(photoViewer16.w3);
                        photoViewer16.q(true);
                        photoViewer16.w3.setVisibility(0);
                        break;
                    }
                }
                break;
        }
    }
}
