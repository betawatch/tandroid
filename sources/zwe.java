// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zwe implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public int b = 0;
    public final /* synthetic */ oxe c;

    public /* synthetic */ zwe(oxe oxeVar, byte b) {
        this.a = b;
        this.c = oxeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        oxe oxeVar = this.c;
        switch (b) {
            case 0:
                oxeVar.K0.setRotation(this.b);
                this.b -= 45;
                oxeVar.K0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(q33.g).start();
                ixe[] ixeVarArr = oxeVar.B0;
                ixe ixeVar = ixeVarArr[0];
                if (ixeVar != null) {
                    Drawable background = ixeVar.getBackground();
                    if (background instanceof gi7) {
                        ((gi7) background).y(false);
                    } else {
                        cve cveVar = oxeVar.w;
                        if (oxeVar.b == 2) {
                            oxeVar.m1 += 45;
                            while (true) {
                                int i = oxeVar.m1;
                                if (i >= 360) {
                                    oxeVar.m1 = i - 360;
                                } else {
                                    oxeVar.n1(oxeVar.e1, 0, true);
                                }
                            }
                        } else if (cveVar != null) {
                            cveVar.n += 45;
                            while (true) {
                                int i2 = cveVar.n;
                                if (i2 >= 360) {
                                    cveVar.n = i2 - 360;
                                } else {
                                    eve.s1(false, false);
                                }
                            }
                        }
                    }
                }
                ixe ixeVar2 = ixeVarArr[1];
                if (ixeVar2 != null) {
                    Drawable background2 = ixeVar2.getBackground();
                    if (background2 instanceof gi7) {
                        ((gi7) background2).y(false);
                        break;
                    }
                }
                break;
            default:
                sue sueVar = oxeVar.W;
                oxeVar.L0.setRotation(this.b);
                this.b -= 45;
                oxeVar.L0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(q33.g).start();
                cve cveVar2 = oxeVar.w;
                if (!cveVar2.i) {
                    int i3 = cveVar2.h;
                    int i4 = cveVar2.e;
                    if (i3 != 0) {
                        if (i4 == 0) {
                            i4 = cveVar2.c;
                        }
                        cveVar2.e = cveVar2.f;
                        cveVar2.f = cveVar2.g;
                        cveVar2.g = i3;
                        cveVar2.h = i4;
                        i3 = i4;
                    } else {
                        if (i4 == 0) {
                            i4 = cveVar2.c;
                        }
                        cveVar2.e = cveVar2.f;
                        cveVar2.f = cveVar2.g;
                        cveVar2.g = i4;
                    }
                    oxeVar.a0.e(i3, 3);
                    oxeVar.a0.e(cveVar2.g, 2);
                    oxeVar.a0.e(cveVar2.f, 1);
                    q qVar = oxeVar.a0;
                    int i5 = cveVar2.e;
                    if (i5 == 0) {
                        i5 = cveVar2.c;
                    }
                    qVar.e(i5, 0);
                    oxeVar.P0[1].b(0, cveVar2.e);
                    oxeVar.P0[1].b(1, cveVar2.f);
                    oxeVar.P0[1].b(2, cveVar2.g);
                    oxeVar.P0[1].b(3, cveVar2.h);
                    eve.s1(true, true);
                    oxeVar.z0.n1();
                    break;
                } else if (sueVar.j() != null) {
                    sueVar.j().y(false);
                    break;
                }
                break;
        }
    }
}
