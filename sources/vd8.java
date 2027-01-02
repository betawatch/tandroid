// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ vd8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        af8 af8Var;
        Bitmap bitmap;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                n57 n57Var = photoViewer.V4;
                if (n57Var != null) {
                    sc4.I(n57Var.K1).e0(photoViewer.V4.I0(), true, false);
                    break;
                }
                break;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                if (photoViewer2.o3 && photoViewer2.S3 && !a.x) {
                    t7 t7Var = this.b.s0;
                    if (t7Var == null || !t7Var.z()) {
                        t7 t7Var2 = this.b.t0;
                        if (t7Var2 == null || !t7Var2.z()) {
                            ve8 ve8Var = this.b.X1;
                            if (ve8Var == null || ve8Var.getScrollY() == 0) {
                                ui1 ui1Var = this.b.b1;
                                if (ui1Var == null || ui1Var.getVisibility() != 0) {
                                    PhotoViewer photoViewer3 = PhotoViewer.t9;
                                    PhotoViewer photoViewer4 = this.b;
                                    if (photoViewer3 != photoViewer4) {
                                        photoViewer4.u2(false, true);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 2:
                PhotoViewer photoViewer5 = this.b;
                if (photoViewer5.J2 != null || ((af8Var = photoViewer5.j0) != null && af8Var.y)) {
                    if (!photoViewer5.v1) {
                        float n0 = photoViewer5.n0() / this.b.A0();
                        if (this.b.j5) {
                            f = 1.0f;
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.b.V3) >= 500) {
                                PhotoViewer photoViewer6 = this.b;
                                af8 af8Var2 = photoViewer6.j0;
                                if (af8Var2 != null && af8Var2.y) {
                                    f = af8Var2.getBufferedPosition();
                                } else if (photoViewer6.T3) {
                                    sc4 I = sc4.I(photoViewer6.X);
                                    PhotoViewer photoViewer7 = this.b;
                                    float f2 = photoViewer7.d3;
                                    if (f2 == 0.0f) {
                                        f2 = n0;
                                    }
                                    f = I.v(photoViewer7.e5[0], f2);
                                } else {
                                    f = 1.0f;
                                }
                                this.b.V3 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        PhotoViewer photoViewer8 = this.b;
                        if (photoViewer8.P8 || photoViewer8.f8.getVisibility() != 0) {
                            PhotoViewer photoViewer9 = this.b;
                            if (photoViewer9.d3 == 0.0f) {
                                eb2 eb2Var = photoViewer9.d4;
                                if (eb2Var.rewindCount == 0 || (!eb2Var.rewindByBackSeek && !photoViewer9.f4.rewindByBackSeek)) {
                                    photoViewer9.t3.h(false, n0);
                                }
                            }
                            if (f != -1.0f) {
                                this.b.t3.f(f);
                                this.b.e9 = f;
                            }
                        } else {
                            float rightProgress = this.b.g8.getRightProgress();
                            PhotoViewer photoViewer10 = this.b;
                            if (n0 >= rightProgress) {
                                photoViewer10.K2 = false;
                                photoViewer10.q1();
                                this.b.t3.h(false, 0.0f);
                                this.b.D1((int) (r1.g8.getLeftProgress() * this.b.A0()));
                                this.b.i0.invalidate();
                            } else {
                                float leftProgress = n0 - photoViewer10.g8.getLeftProgress();
                                if (leftProgress < 0.0f) {
                                    leftProgress = 0.0f;
                                }
                                n0 = leftProgress / (this.b.g8.getRightProgress() - this.b.g8.getLeftProgress());
                                if (n0 > 1.0f) {
                                    n0 = 1.0f;
                                }
                                this.b.t3.h(false, n0);
                            }
                        }
                        this.b.u3.invalidate();
                        if (this.b.e3 != null && n0 >= 0.0f) {
                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                            PhotoViewer photoViewer11 = this.b;
                            if (elapsedRealtime2 - photoViewer11.g3 >= 1000) {
                                String str = photoViewer11.e3;
                                photoViewer11.g3 = SystemClock.elapsedRealtime();
                                n57 n57Var2 = this.b.V4;
                                if (n57Var2 != null) {
                                    n57Var2.u3 = Float.valueOf(n0);
                                }
                                Utilities.e.b(new kp6(str, n0, (byte) 1));
                            }
                        }
                        this.b.S2();
                    } else if (!photoViewer5.g8.r) {
                        float n02 = photoViewer5.n0() / this.b.A0();
                        PhotoViewer photoViewer12 = this.b;
                        if (photoViewer12.P8 || (photoViewer12.w4 == 0 && photoViewer12.f8.getVisibility() != 0)) {
                            PhotoViewer photoViewer13 = this.b;
                            if (photoViewer13.g2 != 1) {
                                photoViewer13.g8.setProgress(n02);
                            }
                        } else {
                            float rightProgress2 = this.b.g8.getRightProgress();
                            zd8 zd8Var = this.b.g8;
                            if (n02 >= rightProgress2) {
                                zd8Var.setProgress(zd8Var.getLeftProgress());
                                this.b.J2.o0((int) (r0.g8.getLeftProgress() * this.b.A0()));
                                PhotoViewer photoViewer14 = this.b;
                                photoViewer14.K2 = false;
                                photoViewer14.n();
                                PhotoViewer photoViewer15 = this.b;
                                if (photoViewer15.r || photoViewer15.g2 == 1 || photoViewer15.w4 != 0 || photoViewer15.q6 > 0) {
                                    photoViewer15.s1();
                                } else {
                                    photoViewer15.q1();
                                }
                                this.b.i0.invalidate();
                            } else {
                                zd8Var.setProgress(n02);
                            }
                        }
                        this.b.S2();
                    }
                }
                lf8 lf8Var = this.b.I2;
                if (lf8Var != null) {
                    int i = lf8.r;
                    lf8Var.a();
                }
                PhotoViewer photoViewer16 = this.b;
                if (photoViewer16.S3) {
                    pm.i3(photoViewer16.k4, 17L);
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer17 = this.b;
                bh8 a = cc3.b().a();
                if (a != null && a != photoViewer17.d9) {
                    a.b();
                    pm.i3(this, 250L);
                    break;
                } else {
                    photoViewer17.O3 = false;
                    Bitmap bitmap2 = photoViewer17.F3;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        photoViewer17.F3 = null;
                    }
                    photoViewer17.I3 = true;
                    try {
                    } catch (Throwable th) {
                        Bitmap bitmap3 = photoViewer17.F3;
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                            photoViewer17.F3 = null;
                        }
                        xc4.g(th, true);
                    }
                    if (photoViewer17.H2) {
                        Drawable drawable = photoViewer17.A3.getDrawable();
                        if (drawable instanceof BitmapDrawable) {
                            Bitmap bitmap4 = ((BitmapDrawable) drawable).getBitmap();
                            photoViewer17.F3 = bitmap4;
                            if (bitmap4 != null) {
                                ImageView imageView = photoViewer17.A3;
                                if (imageView != null) {
                                    imageView.setVisibility(0);
                                    photoViewer17.A3.setImageBitmap(photoViewer17.F3);
                                }
                                bitmap = photoViewer17.F3;
                            }
                        }
                        bitmap = null;
                    } else {
                        int width = photoViewer17.F2.getWidth();
                        int height = photoViewer17.F2.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a2 = py2.a(width, height);
                        photoViewer17.F3 = a2;
                        photoViewer17.F2.getBitmap(a2);
                        if (photoViewer17.F3 != null) {
                            ImageView imageView2 = photoViewer17.A3;
                            if (imageView2 != null) {
                                imageView2.setVisibility(0);
                                photoViewer17.A3.setImageBitmap(photoViewer17.F3);
                            }
                            bitmap = photoViewer17.F3;
                        }
                        bitmap = null;
                    }
                    photoViewer17.M3 = true;
                    photoViewer17.W();
                    photoViewer17.z3 = photoViewer17.d9.i(photoViewer17.H, bitmap, !photoViewer17.N3);
                    photoViewer17.N3 = true;
                    if (!photoViewer17.H2) {
                        photoViewer17.F3 = null;
                        photoViewer17.J2.z0(null);
                        qe8 qe8Var = photoViewer17.C2;
                        if (qe8Var != null) {
                            qe8Var.removeView(photoViewer17.F2);
                            photoViewer17.C2.removeView(photoViewer17.G2);
                        }
                        photoViewer17.J2.z0(photoViewer17.z3);
                        photoViewer17.I3 = false;
                        photoViewer17.r(true);
                        break;
                    } else {
                        qe8 qe8Var2 = photoViewer17.C2;
                        if (qe8Var2 != null) {
                            qe8Var2.removeView(photoViewer17.F2);
                            photoViewer17.C2.removeView(photoViewer17.G2);
                        }
                        photoViewer17.J2.y0(null);
                        photoViewer17.J2.z0(null);
                        photoViewer17.J2.g0();
                        photoViewer17.J2.z0(photoViewer17.z3);
                        photoViewer17.r(true);
                        photoViewer17.z3.setVisibility(0);
                        break;
                    }
                }
                break;
        }
    }
}
