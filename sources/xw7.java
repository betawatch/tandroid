// default package

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xw7(m59 m59Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.c = m59Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // java.lang.Runnable
    public final void run() {
        Object[] objArr;
        ?? r5;
        CheckBoxBase checkBoxBase;
        CheckBoxBase[] checkBoxBaseArr;
        CheckBoxBase checkBoxBase2;
        Bitmap bitmap = null;
        r9 = null;
        r9 = null;
        Object[] objArr2 = null;
        r9 = false;
        boolean z = false;
        byte b = 1;
        switch (this.a) {
            case 0:
                yw7 yw7Var = (yw7) this.c;
                boolean z2 = this.b;
                try {
                    HashMap hashMap = (HashMap) yw7Var.c.e;
                    String str = (String) hashMap.get(z2 ? "style-dark.json" : "style.json");
                    if (str == null) {
                        str = (String) hashMap.get("style.json");
                    }
                    so6 so6Var = new so6(str);
                    int M = pm.M(277.0f);
                    int M2 = pm.M(195.0f);
                    long[] jArr = new long[4];
                    long[] jArr2 = new long[2];
                    double[][][] dArr = yw7.h;
                    int i = yw7.n;
                    yw7.n = i + 1;
                    double[][] dArr2 = dArr[i % 3];
                    int length = dArr2.length;
                    int i2 = 0;
                    while (i2 < length) {
                        try {
                            double[] dArr3 = dArr2[i2];
                            AtomicLong atomicLong = ko6.r;
                            long j = atomicLong.get();
                            long nanoTime = System.nanoTime();
                            int i3 = length;
                            int i4 = i2;
                            oo6.a(new jye(yw7Var.c, so6Var, pm.p), dArr3[0], dArr3[1], M, M2);
                            jArr[0] = (System.nanoTime() - nanoTime) + jArr[0];
                            jArr2[0] = (atomicLong.get() - j) + jArr2[0];
                            jye jyeVar = new jye(yw7Var.c, so6Var, pm.p);
                            long nanoTime2 = System.nanoTime();
                            oo6.a(jyeVar, dArr3[0], dArr3[1], M, M2);
                            jArr[1] = (System.nanoTime() - nanoTime2) + jArr[1];
                            long nanoTime3 = System.nanoTime();
                            oo6.a(jyeVar, dArr3[0], dArr3[1], M, M2);
                            jArr[2] = (System.nanoTime() - nanoTime3) + jArr[2];
                            long j2 = atomicLong.get();
                            long nanoTime4 = System.nanoTime();
                            bitmap = oo6.a(new jye(yw7Var.c, so6Var, pm.p), dArr3[0] + 0.0054d, dArr3[1], M, M2);
                            jArr[3] = (System.nanoTime() - nanoTime4) + jArr[3];
                            jArr2[1] = (atomicLong.get() - j2) + jArr2[1];
                            i2 = i4 + 1;
                            length = i3;
                        } catch (Throwable th) {
                            th = th;
                            r5 = 1;
                            qe4.g(th, r5);
                            pm.h3(new ww7(yw7Var, th, r5));
                            return;
                        }
                    }
                    int length2 = dArr2.length;
                    Locale locale = Locale.US;
                    Integer valueOf = Integer.valueOf(M);
                    Integer valueOf2 = Integer.valueOf(M2);
                    Bitmap bitmap2 = bitmap;
                    double d = length2;
                    r5 = 1;
                    try {
                        objArr = true;
                        try {
                            String format = String.format(locale, "preview %dx%d, %d places:%n cold %.0f ms, %.0f KB%n disk %.0f ms, memory %.0f ms%n 600m away %.0f ms, %.0f KB", valueOf, valueOf2, Integer.valueOf(length2), Double.valueOf((jArr[0] / 1000000.0d) / d), Double.valueOf((jArr2[0] / 1024.0d) / d), Double.valueOf((jArr[1] / 1000000.0d) / d), Double.valueOf((jArr[2] / 1000000.0d) / d), Double.valueOf((jArr[3] / 1000000.0d) / d), Double.valueOf((jArr2[1] / 1024.0d) / d));
                            Log.i("OfflineMap", format.replace('\n', ' '));
                            pm.h3(new xc7(yw7Var, format, bitmap2, (byte) 29));
                            break;
                        } catch (Throwable th2) {
                            th = th2;
                            r5 = objArr;
                            qe4.g(th, r5);
                            pm.h3(new ww7(yw7Var, th, r5));
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        qe4.g(th, r5);
                        pm.h3(new ww7(yw7Var, th, r5));
                        return;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    objArr = true;
                }
            case 1:
                g38 g38Var = (g38) this.c;
                if (!this.b) {
                    g38Var.B0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                ((i98) this.c).e.t0.M.C(1 - (this.b ? 1 : 0));
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z3 = this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (!z3) {
                    photoViewer.Z0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                boolean z4 = this.b;
                RectF rectF = ProfileActivity.o7;
                profileActivity.w4(z4, true);
                break;
            case 5:
                ((FrameLayout) this.c).setVisibility(this.b ? 4 : 0);
                break;
            case 6:
                j4h.u(((ww8) this.c).e.getParentActivity(), rf6.M0(this.b ? 2131746235 : 2131746237, null));
                break;
            case 7:
                bo9 bo9Var = (bo9) this.c;
                fp9 fp9Var = bo9Var.a;
                boolean z5 = !this.b;
                TLObject tLObject = bo9Var.K;
                if (tLObject instanceof zlc) {
                    ((zlc) tLObject).checked = z5;
                } else if (tLObject instanceof emc) {
                    ((emc) tLObject).checked = z5;
                }
                View view = fp9Var.Q;
                if (view != null) {
                    bo9Var.r.a = view;
                }
                bo9Var.r.f(-1, z5, true);
                View view2 = fp9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 8:
                ((fq9) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 9:
                dv9 dv9Var = (dv9) this.c;
                dv9Var.S.a0 = this.b ? 1.0f : 0.0f;
                dv9Var.O = true;
                dv9Var.requestLayout();
                break;
            case 10:
                qv9 qv9Var = (qv9) this.c;
                boolean z6 = this.b;
                e11 e11Var = qv9Var.e;
                boolean z7 = !z6;
                e11Var.getClass();
                e11Var.y = z7;
                break;
            case 11:
                e6a e6aVar = (e6a) this.c;
                if (!this.b) {
                    e6aVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                hoa hoaVar = (hoa) this.c;
                hoaVar.v("permission result: " + this.b);
                if (hoaVar.r()) {
                    hoaVar.d("permission_result", true);
                    break;
                } else {
                    hoaVar.u(null);
                    break;
                }
            case 13:
                cqa cqaVar = (cqa) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = cqaVar.r;
                bqa bqaVar = cqaVar.n;
                if (bqaVar != null) {
                    bqaVar.P(cqaVar.f, z8);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((bqa) arrayList.get(i5)).P(cqaVar.f, z8);
                }
                break;
            case 14:
                dqa dqaVar = (dqa) this.c;
                boolean z9 = this.b;
                ArrayList arrayList2 = dqaVar.r;
                bqa bqaVar2 = dqaVar.n;
                if (bqaVar2 != null) {
                    bqaVar2.P(dqaVar.c0, z9);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((bqa) arrayList2.get(i6)).P(dqaVar.c0, z9);
                }
                break;
            case 15:
                iua iuaVar = (iua) this.c;
                if (!this.b) {
                    iuaVar.k2.setVisibility(8);
                    break;
                }
                break;
            case 16:
                zxa zxaVar = (zxa) this.c;
                zxaVar.y2(zxaVar.n3, pm.X2(rf6.a0(null, null, this.b ? 2131750304 : 2131750301, zxaVar.s1())), true);
                break;
            case 17:
                tr1 tr1Var = (tr1) this.c;
                boolean z10 = this.b;
                zxa zxaVar2 = (zxa) tr1Var.d0;
                etc x1 = zxaVar2.x1(z10);
                if (x1 != null) {
                    zxaVar2.f3 = true;
                    zxaVar2.n2(x1, zxaVar2.D2);
                } else {
                    nxc y1 = zxaVar2.y1(z10);
                    if (y1 != null) {
                        zxaVar2.f3 = true;
                        zxaVar2.p2(y1.slug, y1, zxaVar2.D2);
                    }
                }
                zxaVar2.T2 = -1;
                c41 c41Var = c41.x;
                if (c41Var != null) {
                    c41Var.c(0L, false);
                    break;
                }
                break;
            case 18:
                m59 m59Var = (m59) this.c;
                boolean z11 = this.b;
                b93 b93Var = (b93) ((id1) m59Var.b).f;
                b93Var.getClass();
                fk5 fk5Var = (fk5) b93Var.a;
                a7i.q(fk5Var.k);
                if (z11 && fk5Var.m == null) {
                    fk5Var.f();
                    break;
                }
                break;
            case 19:
                sdb sdbVar = (sdb) this.c;
                if (!this.b) {
                    sdbVar.k2.n1.setVisibility(8);
                    break;
                }
                break;
            case 20:
                l0f l0fVar = (l0f) this.c;
                boolean z12 = this.b;
                pm.h3(new f0f(l0fVar, b));
                hc2 hc2Var = l0fVar.O;
                if (hc2Var != null) {
                    hc2Var.setVisibility(0);
                    if (!z12) {
                        hc2 hc2Var2 = l0fVar.O;
                        int l2 = hc2Var2.l2(l0fVar.S);
                        k0f k0fVar = l0fVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = hc2Var2.n7;
                        if (checkBoxBaseArr2 != null && l2 >= 0 && l2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[l2]) != null && k0fVar != null && (checkBoxBaseArr = k0fVar.n7) != null && l2 >= 0 && l2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[l2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    hc2 hc2Var3 = l0fVar.O;
                    hc2Var3.i6 = -1;
                    hc2Var3.invalidate();
                }
                xt1 xt1Var = l0fVar.g0;
                if (xt1Var != null) {
                    pm.h3(xt1Var);
                    l0fVar.g0 = null;
                    break;
                }
                break;
            case 21:
                ((rjf) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 22:
                ((kgf) this.c).Q(this.b);
                break;
            case 23:
                ((VideoCapturerDevice) this.c).lambda$new$0(this.b);
                break;
            case 24:
                ((VideoSource) this.c).lambda$setIsScreencast$1(this.b);
                break;
            case 25:
                ((VoIPService) this.c).lambda$startGroupCall$30(this.b);
                break;
            case 26:
                ((AudioManager) this.c).setSpeakerphoneOn(this.b);
                break;
            case 27:
                ((View) this.c).setVisibility(this.b ? 0 : 8);
                break;
            default:
                z zVar = (z) this.c;
                boolean z13 = this.b;
                if (!zVar.A && zVar.v != 0) {
                    zVar.v = 0L;
                    zVar.o.set(false);
                    zVar.U = "Widget engine stopped";
                    w9g w9gVar = zVar.R;
                    if (w9gVar != null) {
                        if (z13) {
                            if (w9gVar.n && w9gVar.m && !w9gVar.o) {
                                objArr2 = 1;
                            }
                            w9gVar.n();
                            if (objArr2 != null) {
                                if (w9gVar.d != null) {
                                    rhf.a(w9gVar, true);
                                    break;
                                } else {
                                    w9gVar.a();
                                    break;
                                }
                            }
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - w9gVar.C > 60000) {
                                w9gVar.C = elapsedRealtime;
                                w9gVar.B = 0;
                            }
                            if (w9gVar.n) {
                                int i7 = w9gVar.B;
                                w9gVar.B = i7 + 1;
                                if (i7 < 2) {
                                    z = true;
                                }
                            }
                            w9gVar.n();
                            if (w9gVar.d != null) {
                                rhf.a(w9gVar, z);
                            } else if (z) {
                                w9gVar.a();
                            }
                            if (!z) {
                                w9gVar.g("Widget engine stopped");
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xw7(i98 i98Var, int i) {
        this.a = (byte) 2;
        this.c = i98Var;
        this.b = i;
    }

    public /* synthetic */ xw7(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
