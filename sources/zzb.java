// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zzb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public int b = 0;
    public final /* synthetic */ y0c c;

    public /* synthetic */ zzb(y0c y0cVar, byte b) {
        this.a = b;
        this.c = y0cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        y0c y0cVar = this.c;
        switch (b) {
            case 0:
                y0cVar.H0.setRotation(this.b);
                this.b -= 45;
                y0cVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(f73.g).start();
                o0c[] o0cVarArr = y0cVar.y0;
                o0c o0cVar = o0cVarArr[0];
                if (o0cVar != null) {
                    Drawable background = o0cVar.getBackground();
                    if (background instanceof yn7) {
                        ((yn7) background).y(false);
                    } else {
                        cyb cybVar = y0cVar.w;
                        if (y0cVar.b == 2) {
                            y0cVar.j1 += 45;
                            while (true) {
                                int i = y0cVar.j1;
                                if (i >= 360) {
                                    y0cVar.j1 = i - 360;
                                } else {
                                    y0cVar.g1(y0cVar.b1, 0, true);
                                }
                            }
                        } else if (cybVar != null) {
                            cybVar.n += 45;
                            while (true) {
                                int i2 = cybVar.n;
                                if (i2 >= 360) {
                                    cybVar.n = i2 - 360;
                                } else {
                                    eyb.r1(false, false);
                                }
                            }
                        }
                    }
                }
                o0c o0cVar2 = o0cVarArr[1];
                if (o0cVar2 != null) {
                    Drawable background2 = o0cVar2.getBackground();
                    if (background2 instanceof yn7) {
                        ((yn7) background2).y(false);
                        break;
                    }
                }
                break;
            default:
                sxb sxbVar = y0cVar.T;
                y0cVar.I0.setRotation(this.b);
                this.b -= 45;
                y0cVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(f73.g).start();
                cyb cybVar2 = y0cVar.w;
                if (!cybVar2.i) {
                    int i3 = cybVar2.h;
                    int i4 = cybVar2.e;
                    if (i3 != 0) {
                        if (i4 == 0) {
                            i4 = cybVar2.c;
                        }
                        cybVar2.e = cybVar2.f;
                        cybVar2.f = cybVar2.g;
                        cybVar2.g = i3;
                        cybVar2.h = i4;
                        i3 = i4;
                    } else {
                        if (i4 == 0) {
                            i4 = cybVar2.c;
                        }
                        cybVar2.e = cybVar2.f;
                        cybVar2.f = cybVar2.g;
                        cybVar2.g = i4;
                    }
                    y0cVar.X.e(i3, 3);
                    y0cVar.X.e(cybVar2.g, 2);
                    y0cVar.X.e(cybVar2.f, 1);
                    p pVar = y0cVar.X;
                    int i5 = cybVar2.e;
                    if (i5 == 0) {
                        i5 = cybVar2.c;
                    }
                    pVar.e(i5, 0);
                    y0cVar.M0[1].b(0, cybVar2.e);
                    y0cVar.M0[1].b(1, cybVar2.f);
                    y0cVar.M0[1].b(2, cybVar2.g);
                    y0cVar.M0[1].b(3, cybVar2.h);
                    eyb.r1(true, true);
                    y0cVar.w0.m1();
                    break;
                } else if (sxbVar.k() != null) {
                    sxbVar.k().y(false);
                    break;
                }
                break;
        }
    }
}
