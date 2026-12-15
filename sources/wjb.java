// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wjb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nlb b;

    public /* synthetic */ wjb(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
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
        mlb mlbVar;
        clb clbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                nlbVar.q();
                break;
            case 1:
                if (nlbVar.u2 >= 0) {
                    ij7.e1().edit().putFloat("frontflash_warmth", nlbVar.s.o).putFloat("frontflash_intensity", nlbVar.s.p).apply();
                }
                nlbVar.s.e(0.0f, 240L, null);
                nlbVar.F0.setSelected(false);
                break;
            case 2:
                nlbVar.getClass();
                nlbVar.e(1.0f, true, new wjb(nlbVar, (byte) 5));
                nlbVar.c1.b(true, true);
                break;
            case 3:
                nlbVar.k();
                nlbVar.X1 = false;
                int i2 = nlbVar.c;
                if (nlbVar.L1 == null) {
                    nlbVar.p(true);
                    break;
                } else {
                    nlbVar.x();
                    xjb xjbVar = new xjb(nlbVar, b2);
                    if (nlbVar.I1 == null) {
                        whb whbVar = nlbVar.L1;
                        if (whbVar.K && !whbVar.v() && !whbVar.g) {
                            long j = whbVar.h0;
                            if (j > 0 && !whbVar.n) {
                                long j2 = (long) ((whbVar.a0 - whbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    whbVar.a0 = (59000.0f / whbVar.h0) + whbVar.Z;
                                    arrayList.add(whbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            whb g = whbVar.g();
                                            float f = whbVar.Z;
                                            float f2 = whbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + whbVar.Z;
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
                                nlbVar.I1 = arrayList;
                                if (arrayList != null) {
                                    nlbVar.J1 = new ArrayList();
                                    nlbVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < nlbVar.I1.size(); i3 = go4.g(i3, i3, 1, nlbVar.K1)) {
                                        nlbVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        nlbVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (nlbVar.I1 != null) {
                        ArrayList arrayList2 = nlbVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (nlbVar.J1.contains(num)) {
                                whb whbVar2 = (whb) nlbVar.I1.get(num.intValue());
                                whb whbVar3 = nlbVar.L1;
                                if (whbVar3 == whbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = nlbVar.d1.getText();
                                    ArrayList Y = ij7.s1(i2).m5() ? my6.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = nlbVar.L1.C0;
                                    ArrayList Y2 = ij7.s1(i2).m5() ? my6.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    whb whbVar4 = nlbVar.L1;
                                    whbVar4.k = (TextUtils.equals(whbVar4.C0, charSequenceArr[i]) && my6.M(Y, Y2)) ? i : 1;
                                    nlbVar.L1.C0 = new SpannableString(nlbVar.d1.getText());
                                } else if (whbVar2.C0 == null) {
                                    whbVar3.k = i;
                                    whbVar3.C0 = new SpannableString("");
                                }
                                xjbVar.a(whbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {nlbVar.d1.getText()};
                        ArrayList Y3 = ij7.s1(i2).m5() ? my6.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = ij7.s1(i2).m5() ? my6.d0(i2).Y(new CharSequence[]{nlbVar.L1.C0}, true, true) : new ArrayList();
                        whb whbVar5 = nlbVar.L1;
                        whbVar5.k = (TextUtils.equals(whbVar5.C0, charSequenceArr3[0]) && my6.M(Y3, Y4)) ? false : true;
                        nlbVar.L1.C0 = new SpannableString(nlbVar.d1.getText());
                        xjbVar.a(nlbVar.L1);
                    }
                    long j6 = wkc.h(i2).n;
                    TLRPC.InputPeer inputPeer = nlbVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = ri3.m(inputPeer);
                    }
                    nlbVar.L1 = null;
                    nlbVar.w = true;
                    nlbVar.x = j6;
                    nlbVar.D2 = true;
                    nlbVar.m();
                    d0b d0bVar = new d0b(nlbVar, j6, (byte) 6);
                    elb elbVar = nlbVar.y;
                    if (elbVar != null) {
                        elbVar.b(j6, d0bVar);
                    } else {
                        d0bVar.run();
                    }
                    ij7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                whb whbVar6 = nlbVar.L1;
                if (whbVar6 != null) {
                    whbVar6.y0 = !whbVar6.y0;
                    clb clbVar2 = nlbVar.Y0;
                    if (clbVar2 != null) {
                        clbVar2.u(whbVar6);
                    }
                    rkb rkbVar = nlbVar.w1;
                    if (rkbVar != null && rkbVar.s0 != null) {
                        while (r7 < nlbVar.w1.s0.getChildCount()) {
                            View childAt = nlbVar.w1.s0.getChildAt(r7);
                            if (childAt instanceof ha7) {
                                ((ha7) childAt).setupTheme(nlbVar.L1);
                            }
                            r7++;
                        }
                    }
                    nlbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                nlbVar.O();
                break;
            case 6:
                nlbVar.p(true);
                break;
            case 7:
                nlbVar.d = false;
                bm.N3(nlbVar.b);
                if (nlbVar.C0 != null) {
                    if (nlbVar.R1) {
                        CameraController.getInstance().stopVideoRecording(nlbVar.C0.getCameraSession(), false);
                    }
                    nlbVar.u(false);
                }
                clb clbVar3 = nlbVar.Y0;
                if (clbVar3 != null) {
                    clbVar3.set(null);
                }
                nlbVar.y();
                nlbVar.x();
                File file = nlbVar.H1;
                if (file != null && !nlbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                nlbVar.H1 = null;
                bm.g3(new wjb(nlbVar, (byte) 15), 16L);
                ilb ilbVar = nlbVar.G;
                if (ilbVar != null) {
                    ilbVar.f(false);
                }
                if (nlbVar.y2 != null) {
                    nlbVar.y2 = null;
                }
                nlbVar.m2 = null;
                nlb nlbVar2 = nlb.H2;
                if (nlbVar2 != null) {
                    nlbVar2.p(false);
                }
                nlb.H2 = null;
                mlb mlbVar2 = nlbVar.n;
                if (mlbVar2 != null) {
                    mlbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                bib bibVar = nlbVar.m0;
                if (bibVar != null) {
                    bibVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                blb blbVar = nlbVar.B0;
                if (blbVar != null) {
                    blbVar.b();
                    break;
                }
                break;
            case 8:
                nlbVar.a0(false);
                break;
            case 9:
                nlbVar.B0.setCameraThumb(nlbVar.z());
                skb skbVar = nlbVar.C0;
                if (skbVar != null) {
                    skbVar.destroy(true, null);
                    bm.E2(nlbVar.C0);
                    blb blbVar2 = nlbVar.B0;
                    if (blbVar2 != null) {
                        blbVar2.setCameraView(null);
                    }
                    nlbVar.C0 = null;
                    break;
                }
                break;
            case 10:
                nlbVar.B0.setCameraThumb(nlbVar.z());
                break;
            case 11:
                nlbVar.B0.setCameraThumb(nlbVar.z());
                break;
            case 12:
                mlb mlbVar3 = nlbVar.n;
                s83 s83Var = nlbVar.a;
                new m41(mlbVar3, s83Var).Q(R.raw.voip_invite, 36, bm.Q2(fi6.M0(2131744138, null), vxb.Rc, 0, new hkb(nlbVar, (byte) 1), s83Var)).k(true);
                break;
            case 13:
                nlbVar.l0(-1, false, true);
                break;
            case 14:
                nlbVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = nlbVar.f;
                if (windowManager != null && (mlbVar = nlbVar.n) != null && mlbVar.getParent() != null) {
                    windowManager.removeView(nlbVar.n);
                    break;
                }
                break;
            case 16:
                nlbVar.d(false);
                nlbVar.n2 = null;
                break;
            case 17:
                if (nlbVar.g0 == 1) {
                    nlbVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                jkb jkbVar = nlbVar.e1;
                if (jkbVar != null) {
                    int i5 = -(bm.M(24.0f) + nlbVar.d1.getEditTextHeight());
                    jkbVar.setTranslationY(i5 - (nlbVar.a1 != null ? r0.getContentHeight() - bm.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                nlbVar.e(1.0f, true, new wjb(nlbVar, (byte) 26));
                break;
            case 20:
                blb blbVar3 = nlbVar.B0;
                if (blbVar3 != null) {
                    blbVar3.c.b(nlbVar.E0.E ? (n79) nlbVar.D0.d : null);
                    break;
                }
                break;
            case 21:
                nlbVar.m0(true);
                break;
            case 22:
                nlbVar.r();
                break;
            case 23:
                dlb dlbVar = nlbVar.d1;
                if (dlbVar != null) {
                    dlbVar.m();
                    break;
                }
                break;
            case 24:
                if (nlbVar.h0 == -1 && nlbVar.g0 == 1) {
                    dlb dlbVar2 = nlbVar.d1;
                    if (!dlbVar2.p0 && !dlbVar2.O1) {
                        k2c k2cVar = nlbVar.a1;
                        if (!k2cVar.Q) {
                            jkb jkbVar2 = nlbVar.e1;
                            if (jkbVar2.N) {
                                jkbVar2.d(false, true);
                                break;
                            } else {
                                nlbVar.l0(0, false, true);
                                rkb rkbVar2 = nlbVar.w1;
                                if (rkbVar2 != null) {
                                    rkbVar2.L0(2);
                                    rkbVar2.Q1 = true;
                                    rkbVar2.f0(true);
                                    nlbVar.w1.n0 = true;
                                    break;
                                }
                            }
                        } else {
                            k2cVar.Q = false;
                            if (k2cVar.F && k2cVar.h == null) {
                                k2cVar.H = true;
                                e2c e2cVar = k2cVar.a;
                                if (e2cVar != null) {
                                    e2cVar.Q(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                nlbVar.O1 = true;
                nlbVar.c1.setShareEnabled(false);
                ct3 ct3Var = nlbVar.f1;
                ct3Var.getClass();
                ct3Var.c(fi6.N0("VideoConvertFail"));
                break;
            case 27:
                rjb rjbVar = nlbVar.r0;
                if (rjbVar != null) {
                    rjbVar.dismiss();
                }
                nlbVar.J(2, true);
                break;
            case 28:
                if (!nlbVar.L1.b0 && nlbVar.r0 != null && (clbVar = nlbVar.Y0) != null) {
                    clbVar.g(new xjb(nlbVar, b3), clbVar, nlbVar.x1, nlbVar.A1);
                }
                nlbVar.J(1, true);
                break;
            default:
                nlbVar.j0(false);
                nlbVar.f2 = null;
                break;
        }
    }
}
