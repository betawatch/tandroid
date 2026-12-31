// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class xcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ neb b;

    public /* synthetic */ xcb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02eb  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        meb mebVar;
        deb debVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                nebVar.q();
                break;
            case 1:
                if (nebVar.x2 >= 0) {
                    gg7.g1().edit().putFloat("frontflash_warmth", nebVar.s.o).putFloat("frontflash_intensity", nebVar.s.p).apply();
                }
                nebVar.s.e(0.0f, 240L, null);
                nebVar.I0.setSelected(false);
                break;
            case 2:
                nebVar.getClass();
                nebVar.e(1.0f, true, new xcb(nebVar, (byte) 5));
                nebVar.f1.b(true, true);
                break;
            case 3:
                nebVar.k();
                nebVar.a2 = false;
                int i2 = nebVar.c;
                if (nebVar.O1 == null) {
                    nebVar.p(true);
                    break;
                } else {
                    nebVar.x();
                    ycb ycbVar = new ycb(nebVar, b2);
                    if (nebVar.L1 == null) {
                        bbb bbbVar = nebVar.O1;
                        if (bbbVar.K && !bbbVar.v() && !bbbVar.g) {
                            long j = bbbVar.h0;
                            if (j > 0 && !bbbVar.n) {
                                long j2 = (long) ((bbbVar.a0 - bbbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    bbbVar.a0 = (59000.0f / bbbVar.h0) + bbbVar.Z;
                                    arrayList.add(bbbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            bbb g = bbbVar.g();
                                            float f = bbbVar.Z;
                                            float f2 = bbbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + bbbVar.Z;
                                            g.C0 = "";
                                            j4 += j5;
                                            arrayList.add(g);
                                            j3 = j5;
                                            r7 = r7;
                                            j2 = j2;
                                        }
                                    }
                                }
                                i = r7;
                                nebVar.L1 = arrayList;
                                if (arrayList != null) {
                                    nebVar.M1 = new ArrayList();
                                    nebVar.N1 = new ArrayList();
                                    for (int i3 = i; i3 < nebVar.L1.size(); i3 = zo6.h(i3, i3, 1, nebVar.N1)) {
                                        nebVar.M1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        nebVar.L1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (nebVar.L1 != null) {
                        ArrayList arrayList2 = nebVar.N1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (nebVar.M1.contains(num)) {
                                bbb bbbVar2 = (bbb) nebVar.L1.get(num.intValue());
                                bbb bbbVar3 = nebVar.O1;
                                if (bbbVar3 == bbbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = nebVar.g1.getText();
                                    ArrayList Z = gg7.w1(i2).q5() ? cw6.e0(i2).Z(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = nebVar.O1.C0;
                                    ArrayList Z2 = gg7.w1(i2).q5() ? cw6.e0(i2).Z(charSequenceArr2, true, true) : new ArrayList();
                                    bbb bbbVar4 = nebVar.O1;
                                    bbbVar4.k = (TextUtils.equals(bbbVar4.C0, charSequenceArr[i]) && cw6.N(Z, Z2)) ? i : 1;
                                    nebVar.O1.C0 = new SpannableString(nebVar.g1.getText());
                                } else if (bbbVar2.C0 == null) {
                                    bbbVar3.k = i;
                                    bbbVar3.C0 = new SpannableString("");
                                }
                                ycbVar.a(bbbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {nebVar.g1.getText()};
                        ArrayList Z3 = gg7.w1(i2).q5() ? cw6.e0(i2).Z(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Z4 = gg7.w1(i2).q5() ? cw6.e0(i2).Z(new CharSequence[]{nebVar.O1.C0}, true, true) : new ArrayList();
                        bbb bbbVar5 = nebVar.O1;
                        bbbVar5.k = (TextUtils.equals(bbbVar5.C0, charSequenceArr3[0]) && cw6.N(Z3, Z4)) ? false : true;
                        nebVar.O1.C0 = new SpannableString(nebVar.g1.getText());
                        ycbVar.a(nebVar.O1);
                    }
                    long j6 = zhf.h(i2).n;
                    h4c h4cVar = nebVar.O1.v0;
                    if (h4cVar != null && !(h4cVar instanceof q4c)) {
                        j6 = nth.m(h4cVar);
                    }
                    nebVar.O1 = null;
                    nebVar.w = true;
                    nebVar.x = j6;
                    nebVar.G2 = true;
                    nebVar.m();
                    ys9 ys9Var = new ys9(nebVar, j6, (byte) 10);
                    feb febVar = nebVar.y;
                    if (febVar != null) {
                        febVar.b(j6, ys9Var);
                    } else {
                        ys9Var.run();
                    }
                    gg7.g1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                bbb bbbVar6 = nebVar.O1;
                if (bbbVar6 != null) {
                    bbbVar6.y0 = !bbbVar6.y0;
                    deb debVar2 = nebVar.b1;
                    if (debVar2 != null) {
                        debVar2.u(bbbVar6);
                    }
                    sdb sdbVar = nebVar.z1;
                    if (sdbVar != null && sdbVar.v0 != null) {
                        while (r7 < nebVar.z1.v0.getChildCount()) {
                            View childAt = nebVar.z1.v0.getChildAt(r7);
                            if (childAt instanceof l77) {
                                ((l77) childAt).setupTheme(nebVar.O1);
                            }
                            r7++;
                        }
                    }
                    nebVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                nebVar.O();
                break;
            case 6:
                nebVar.p(true);
                break;
            case 7:
                nebVar.d = false;
                pm.P3(nebVar.b);
                if (nebVar.F0 != null) {
                    if (nebVar.U1) {
                        CameraController.getInstance().stopVideoRecording(nebVar.F0.getCameraSession(), false);
                    }
                    nebVar.u(false);
                }
                deb debVar3 = nebVar.b1;
                if (debVar3 != null) {
                    debVar3.set(null);
                }
                nebVar.y();
                nebVar.x();
                File file = nebVar.K1;
                if (file != null && !nebVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                nebVar.K1 = null;
                pm.i3(new xcb(nebVar, (byte) 15), 16L);
                jeb jebVar = nebVar.J;
                if (jebVar != null) {
                    jebVar.f(false);
                }
                if (nebVar.B2 != null) {
                    nebVar.B2 = null;
                }
                nebVar.p2 = null;
                neb nebVar2 = neb.K2;
                if (nebVar2 != null) {
                    nebVar2.p(false);
                }
                neb.K2 = null;
                meb mebVar2 = nebVar.n;
                if (mebVar2 != null) {
                    mebVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                kna knaVar = nebVar.p0;
                if (knaVar != null) {
                    knaVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                ceb cebVar = nebVar.E0;
                if (cebVar != null) {
                    cebVar.b();
                    break;
                }
                break;
            case 8:
                nebVar.a0(false);
                break;
            case 9:
                nebVar.E0.setCameraThumb(nebVar.z());
                tdb tdbVar = nebVar.F0;
                if (tdbVar != null) {
                    tdbVar.destroy(true, null);
                    pm.F2(nebVar.F0);
                    ceb cebVar2 = nebVar.E0;
                    if (cebVar2 != null) {
                        cebVar2.setCameraView(null);
                    }
                    nebVar.F0 = null;
                    break;
                }
                break;
            case 10:
                nebVar.E0.setCameraThumb(nebVar.z());
                break;
            case 11:
                nebVar.E0.setCameraThumb(nebVar.z());
                break;
            case 12:
                meb mebVar3 = nebVar.n;
                j63 j63Var = nebVar.a;
                new j41(mebVar3, j63Var).Q(R.raw.voip_invite, 36, pm.S2(rf6.M0(2131743995, null), ave.Rc, 0, new idb(nebVar, (byte) 1), j63Var)).k(true);
                break;
            case 13:
                nebVar.l0(-1, false, true);
                break;
            case 14:
                nebVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = nebVar.f;
                if (windowManager != null && (mebVar = nebVar.n) != null && mebVar.getParent() != null) {
                    windowManager.removeView(nebVar.n);
                    break;
                }
                break;
            case 16:
                nebVar.d(false);
                nebVar.q2 = null;
                break;
            case 17:
                if (nebVar.j0 == 1) {
                    nebVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                kdb kdbVar = nebVar.h1;
                if (kdbVar != null) {
                    int i5 = -(pm.M(24.0f) + nebVar.g1.getEditTextHeight());
                    kdbVar.setTranslationY(i5 - (nebVar.d1 != null ? r0.getContentHeight() - pm.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                nebVar.e(1.0f, true, new xcb(nebVar, (byte) 26));
                break;
            case 20:
                ceb cebVar3 = nebVar.E0;
                if (cebVar3 != null) {
                    cebVar3.c.b(nebVar.H0.H ? (l39) nebVar.G0.d : null);
                    break;
                }
                break;
            case 21:
                nebVar.m0(true);
                break;
            case 22:
                nebVar.r();
                break;
            case 23:
                eeb eebVar = nebVar.g1;
                if (eebVar != null) {
                    eebVar.m();
                    break;
                }
                break;
            case 24:
                if (nebVar.k0 == -1 && nebVar.j0 == 1) {
                    eeb eebVar2 = nebVar.g1;
                    if (!eebVar2.s0 && !eebVar2.R1) {
                        oze ozeVar = nebVar.d1;
                        if (!ozeVar.T) {
                            kdb kdbVar2 = nebVar.h1;
                            if (kdbVar2.Q) {
                                kdbVar2.d(false, true);
                                break;
                            } else {
                                nebVar.l0(0, false, true);
                                sdb sdbVar2 = nebVar.z1;
                                if (sdbVar2 != null) {
                                    sdbVar2.L0(2);
                                    sdbVar2.V1 = true;
                                    sdbVar2.f0(true);
                                    nebVar.z1.q0 = true;
                                    break;
                                }
                            }
                        } else {
                            ozeVar.T = false;
                            if (ozeVar.I && ozeVar.h == null) {
                                ozeVar.K = true;
                                hze hzeVar = ozeVar.a;
                                if (hzeVar != null) {
                                    hzeVar.U(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                nebVar.R1 = true;
                nebVar.f1.setShareEnabled(false);
                fs3 fs3Var = nebVar.i1;
                fs3Var.getClass();
                fs3Var.c(rf6.N0("VideoConvertFail"));
                break;
            case 27:
                tcb tcbVar = nebVar.u0;
                if (tcbVar != null) {
                    tcbVar.dismiss();
                }
                nebVar.J(2, true);
                break;
            case 28:
                if (!nebVar.O1.b0 && nebVar.u0 != null && (debVar = nebVar.b1) != null) {
                    debVar.g(new ycb(nebVar, b3), debVar, nebVar.A1, nebVar.D1);
                }
                nebVar.J(1, true);
                break;
            default:
                nebVar.j0(false);
                nebVar.i2 = null;
                break;
        }
    }
}
