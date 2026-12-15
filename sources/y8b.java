// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y8b(tz3 tz3Var, int i) {
        this.a = (byte) 4;
        this.b = tz3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String[] G0;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                v11.u(((z8b) obj).getContext(), ii6.M0(2131744526, null));
                break;
            case 1:
                v11.u(((a9b) obj).getContext(), ii6.M0(2131744526, null));
                break;
            case 2:
                tbb tbbVar = (tbb) obj;
                tbbVar.n0.a(tbbVar.k0.f0, tbbVar.l0.isAttachedToWindow());
                break;
            case 3:
                ccb ccbVar = (ccb) obj;
                if (ccbVar.isShowing()) {
                    ccbVar.z0(true);
                    break;
                }
                break;
            case 4:
                ((tz3) obj).p0(0);
                break;
            case 5:
                ncb ncbVar = (ncb) obj;
                if (!ncbVar.x) {
                    ncbVar.E = 0.0f;
                    break;
                }
                break;
            case 6:
                qy6.d0(glc.t0).d(2, null, ((hdb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 7:
                ((bfb) obj).b();
                break;
            case 8:
                au3 au3Var = (au3) obj;
                au3Var.c(au3Var.b);
                au3Var.c = false;
                break;
            case 9:
                ((mjb) obj).run();
                break;
            case 10:
                nn9 nn9Var = (nn9) obj;
                nn9Var.c();
                nn9Var.a(true);
                break;
            case 11:
                ((hfb) obj).a(null);
                break;
            case 12:
                ((ogb) obj).K();
                break;
            case 13:
                vgb vgbVar = (vgb) obj;
                ArrayList arrayList3 = vgbVar.c;
                if (arrayList3 != null) {
                    vgbVar.a.a1 = arrayList3;
                }
                ff8 ff8Var = vgbVar.a;
                long j = vgbVar.b;
                if (ff8Var.c1 != j || ff8Var.a1 != null) {
                    ff8Var.c1 = j;
                    ff8Var.b1();
                    ff8Var.Z0();
                    ff8Var.W0(true);
                    TL_stories.PeerStories peerStories = ff8Var.k0.Q0;
                    cgb cgbVar = ff8Var.t1;
                    if (peerStories == null) {
                        TL_stories.PeerStories x = cgbVar.x(j);
                        if (x == null) {
                            x = cgbVar.y(j);
                            z = true;
                        }
                        cgbVar.U(x, z);
                        break;
                    } else {
                        cgbVar.U(peerStories, true);
                        break;
                    }
                }
                break;
            case 14:
                ((dd6) obj).e(true);
                break;
            case 15:
                ((yhb) obj).requestLayout();
                break;
            case 16:
                yib yibVar = (yib) obj;
                vm5 vm5Var = yibVar.c;
                if (vm5Var != null) {
                    vm5Var.f(true);
                    yibVar.c = null;
                }
                yibVar.b(false);
                break;
            case 17:
                wib wibVar = (wib) obj;
                if (wibVar.w) {
                    wibVar.F = true;
                    wibVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    wibVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    wibVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    wibVar.invalidate();
                    break;
                }
                break;
            case 18:
                o61 o61Var = (o61) obj;
                if (o61Var != null) {
                    o61Var.setLoading(false);
                    break;
                }
                break;
            case 19:
                ((yjb) ((zba) obj).n).fullScroll(sv7.N1);
                break;
            case 20:
                wlb wlbVar = (wlb) obj;
                wlbVar.V.onTouchEvent(bm.S());
                wlbVar.U.y(bm.S());
                break;
            case 21:
                xlb xlbVar = (xlb) ((iy4) obj).o0;
                xlbVar.u(true);
                xlbVar.B0.setCameraThumb(xlbVar.z());
                break;
            case 22:
                clb clbVar = (clb) obj;
                xlb xlbVar2 = clbVar.c0;
                if (!xlbVar2.R1 && !xlbVar2.Q1 && xlbVar2.C0 != null && xlbVar2.g0 == 0 && xlbVar2.n1 != null) {
                    String M0 = ii6.M0(clbVar.isFrontface() ? 2131744270 : 2131744269, null);
                    vm5 vm5Var2 = xlbVar2.n1;
                    vm5Var2.h = vm5.a(M0, vm5Var2.getTextPaint());
                    xlbVar2.n1.u(M0);
                    xlbVar2.n1.w();
                    mj7.e1().edit().putInt("storysvddualhint", mj7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    break;
                }
                break;
            case 23:
                ((mf0) obj).setVisibility(8);
                break;
            case 24:
                qmb qmbVar = ((zlb) obj).b;
                try {
                    emb embVar = qmbVar.s;
                    if (embVar != null) {
                        if (qmbVar.b) {
                            bm.E2(embVar);
                        } else {
                            qmbVar.n.removeView(embVar);
                        }
                        qmbVar.s = null;
                        qmbVar.q();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 25:
                ((emb) obj).j0.O(true);
                break;
            case 26:
                fpb fpbVar = (fpb) obj;
                int i = fpbVar.a;
                fpbVar.I = null;
                dpb dpbVar = fpbVar.c;
                if (dpbVar != null && dpbVar.getEditField() != null && fpbVar.c.getFieldText() != null) {
                    if (!fpbVar.c.a()) {
                        int selectionStart = fpbVar.c.getEditField().getSelectionStart();
                        int selectionEnd = fpbVar.c.getEditField().getSelectionEnd();
                        if (selectionStart == selectionEnd) {
                            CharSequence fieldText = fpbVar.c.getFieldText();
                            boolean z2 = fieldText instanceof Spanned;
                            oy3[] oy3VarArr = z2 ? (oy3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, oy3.class) : null;
                            if (oy3VarArr != null && oy3VarArr.length > 0 && hoa.E && glc.h(i).p()) {
                                oy3 oy3Var = oy3VarArr[oy3VarArr.length - 1];
                                if (oy3Var != null) {
                                    Spanned spanned = (Spanned) fieldText;
                                    int spanStart = spanned.getSpanStart(oy3Var);
                                    int spanEnd = spanned.getSpanEnd(oy3Var);
                                    if (selectionStart == spanEnd) {
                                        String substring = fieldText.toString().substring(spanStart, spanEnd);
                                        fpbVar.s = true;
                                        fpbVar.b();
                                        fpbVar.W = oy3Var;
                                        fpbVar.c0 = null;
                                        fpbVar.b0 = null;
                                        String str = fpbVar.K;
                                        if (str == null || fpbVar.J != 2 || !str.equals(substring) || fpbVar.y || (arrayList2 = fpbVar.x) == null || arrayList2.isEmpty()) {
                                            int i2 = fpbVar.L + 1;
                                            fpbVar.L = i2;
                                            Runnable runnable = fpbVar.N;
                                            if (runnable != null) {
                                                bm.r(runnable);
                                            }
                                            fpbVar.N = new jy8((Object) fpbVar, (Object) substring, i2, (byte) 26);
                                            ArrayList arrayList4 = fpbVar.x;
                                            if (arrayList4 == null || arrayList4.isEmpty()) {
                                                bm.g3(fpbVar.N, 600L);
                                            } else {
                                                fpbVar.N.run();
                                            }
                                        } else {
                                            fpbVar.w = false;
                                            fpbVar.b();
                                            lib libVar = fpbVar.d;
                                            if (libVar != null) {
                                                libVar.setVisibility(0);
                                                fpbVar.d.invalidate();
                                            }
                                        }
                                        lib libVar2 = fpbVar.d;
                                        if (libVar2 != null) {
                                            libVar2.invalidate();
                                            break;
                                        }
                                    }
                                }
                            } else {
                                bn[] bnVarArr = z2 ? (bn[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, bn.class) : null;
                                if ((bnVarArr == null || bnVarArr.length == 0) && selectionEnd < 52) {
                                    fpbVar.s = true;
                                    fpbVar.b();
                                    fpbVar.W = null;
                                    String substring2 = fieldText.toString().substring(0, selectionEnd);
                                    String str2 = fpbVar.K;
                                    if (str2 == null || fpbVar.J != 1 || !str2.equals(substring2) || fpbVar.y || (arrayList = fpbVar.x) == null || arrayList.isEmpty()) {
                                        int i3 = fpbVar.L + 1;
                                        fpbVar.L = i3;
                                        long currentTimeMillis = System.currentTimeMillis();
                                        if (fpbVar.M == null || Math.abs(currentTimeMillis - fpbVar.O) > 360) {
                                            fpbVar.O = currentTimeMillis;
                                            G0 = bm.G0();
                                        } else {
                                            fpbVar.O = currentTimeMillis;
                                            G0 = fpbVar.M;
                                        }
                                        String[] strArr = G0;
                                        String[] strArr2 = fpbVar.M;
                                        if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                            qy6.d0(i).O(strArr, false);
                                        }
                                        fpbVar.M = strArr;
                                        Runnable runnable2 = fpbVar.N;
                                        if (runnable2 != null) {
                                            bm.r(runnable2);
                                            fpbVar.N = null;
                                        }
                                        fpbVar.N = new qla((Object) fpbVar, (Object) strArr, (Object) substring2, i3, (byte) 11);
                                        ArrayList arrayList5 = fpbVar.x;
                                        if (arrayList5 == null || arrayList5.isEmpty()) {
                                            bm.g3(fpbVar.N, 600L);
                                        } else {
                                            fpbVar.N.run();
                                        }
                                    } else {
                                        fpbVar.w = false;
                                        fpbVar.b();
                                        fpbVar.d.setVisibility(0);
                                        fpbVar.a0 = bm.M(10.0f);
                                        fpbVar.d.invalidate();
                                    }
                                    lib libVar3 = fpbVar.d;
                                    if (libVar3 != null) {
                                        libVar3.invalidate();
                                        break;
                                    }
                                }
                            }
                            Runnable runnable3 = fpbVar.N;
                            if (runnable3 != null) {
                                bm.r(runnable3);
                                fpbVar.N = null;
                            }
                            fpbVar.s = false;
                            lib libVar4 = fpbVar.d;
                            if (libVar4 != null) {
                                libVar4.invalidate();
                                break;
                            }
                        } else {
                            fpbVar.s = false;
                            lib libVar5 = fpbVar.d;
                            if (libVar5 != null) {
                                libVar5.invalidate();
                                break;
                            }
                        }
                    } else {
                        fpbVar.s = false;
                        lib libVar6 = fpbVar.d;
                        if (libVar6 != null) {
                            libVar6.invalidate();
                            break;
                        }
                    }
                } else {
                    fpbVar.s = false;
                    fpbVar.w = true;
                    lib libVar7 = fpbVar.d;
                    if (libVar7 != null) {
                        libVar7.invalidate();
                        break;
                    }
                }
                break;
            case 27:
                qqb qqbVar = (qqb) obj;
                qqbVar.L = null;
                qqbVar.b();
                break;
            case 28:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) obj);
                break;
            default:
                yrb yrbVar = (yrb) obj;
                iua iuaVar = yrbVar.V;
                if (iuaVar != null && yrbVar.b0 != -1) {
                    iuaVar.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ y8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
