// default package

import android.animation.ObjectAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z98(ct8 ct8Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = ct8Var;
        this.b = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        if (r10 >= 2) goto L31;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        CheckBoxBase checkBoxBase;
        CheckBoxBase[] checkBoxBaseArr;
        CheckBoxBase checkBoxBase2;
        boolean z = true;
        switch (this.a) {
            case 0:
                ((ba8) this.c).e.q0.J.D(1 - (this.b ? 1 : 0));
                break;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z2 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!z2) {
                    photoViewer.W0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                boolean z3 = this.b;
                RectF rectF = ProfileActivity.a7;
                profileActivity.Z3(z3, true);
                break;
            case 3:
                ((FrameLayout) this.c).setVisibility(this.b ? 4 : 0);
                break;
            case 4:
                l11.u(((my8) this.c).e.getParentActivity(), ag6.M0(this.b ? 2131746378 : 2131746380, null));
                break;
            case 5:
                rq9 rq9Var = (rq9) this.c;
                vr9 vr9Var = rq9Var.a;
                boolean z4 = !this.b;
                TLObject tLObject = rq9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = vr9Var.Q;
                if (view != null) {
                    rq9Var.r.a = view;
                }
                rq9Var.r.f(-1, z4, true);
                View view2 = vr9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((ct9) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                fu9 fu9Var = (fu9) this.c;
                boolean z5 = this.b;
                fu9Var.O = z5;
                fu9Var.P = fu9Var.F();
                fu9Var.Q = 0;
                fu9Var.R = 0;
                fu9Var.j.b("torch requested: enabled=" + z5 + ", available=" + fu9Var.F() + ", cameraId=" + fu9Var.o + ", facing=" + fu9Var.F);
                fu9Var.a();
                break;
            case 8:
                vx9 vx9Var = (vx9) this.c;
                vx9Var.P.X = this.b ? 1.0f : 0.0f;
                vx9Var.L = true;
                vx9Var.requestLayout();
                break;
            case 9:
                jy9 jy9Var = (jy9) this.c;
                boolean z6 = this.b;
                w01 w01Var = jy9Var.e;
                boolean z7 = !z6;
                w01Var.getClass();
                w01Var.y = z7;
                break;
            case 10:
                ((r2a) this.c).H.presentFragment(new PremiumPreviewFragment(0, this.b ? "upload_speed" : "download_speed"));
                break;
            case 11:
                a9a a9aVar = (a9a) this.c;
                if (!this.b) {
                    a9aVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                bua buaVar = (bua) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = buaVar.r;
                aua auaVar = buaVar.n;
                if (auaVar != null) {
                    auaVar.M(buaVar.f, z8);
                }
                while (r7 < arrayList.size()) {
                    ((aua) arrayList.get(r7)).M(buaVar.f, z8);
                    r7++;
                }
                break;
            case 13:
                cua cuaVar = (cua) this.c;
                boolean z9 = this.b;
                ArrayList arrayList2 = cuaVar.r;
                aua auaVar2 = cuaVar.n;
                if (auaVar2 != null) {
                    auaVar2.M(cuaVar.s0, z9);
                }
                while (r7 < arrayList2.size()) {
                    ((aua) arrayList2.get(r7)).M(cuaVar.s0, z9);
                    r7++;
                }
                break;
            case 14:
                mya myaVar = (mya) this.c;
                if (!this.b) {
                    myaVar.h2.setVisibility(8);
                    break;
                }
                break;
            case 15:
                d2b d2bVar = (d2b) this.c;
                d2bVar.p2(d2bVar.d3, pl.U2(ag6.a0(null, null, this.b ? 2131750377 : 2131750374, d2bVar.n1())), true);
                break;
            case 16:
                m0b m0bVar = (m0b) this.c;
                boolean z10 = this.b;
                d2b d2bVar2 = m0bVar.W;
                TL_stars.SavedStarGift s1 = d2bVar2.s1(z10);
                if (s1 != null) {
                    d2bVar2.V2 = true;
                    d2bVar2.i2(s1, d2bVar2.x2);
                } else {
                    TL_stars.TL_starGiftUnique t1 = d2bVar2.t1(z10);
                    if (t1 != null) {
                        d2bVar2.V2 = true;
                        d2bVar2.h2(t1.slug, t1, d2bVar2.x2);
                    }
                }
                d2bVar2.L2 = -1;
                u31 u31Var = u31.x;
                if (u31Var != null) {
                    u31Var.c(0L, false);
                    break;
                }
                break;
            case 17:
                ct8 ct8Var = (ct8) this.c;
                boolean z11 = this.b;
                or3 or3Var = ((r9b) ct8Var.b).e;
                or3Var.getClass();
                xk5 xk5Var = (xk5) or3Var.a;
                q4f.p(xk5Var.k);
                if (z11 && xk5Var.m == null) {
                    xk5Var.f();
                    break;
                }
                break;
            case 18:
                fib fibVar = (fib) this.c;
                if (!this.b) {
                    fibVar.y2.k1.setVisibility(8);
                    break;
                }
                break;
            case 19:
                y0c y0cVar = (y0c) this.c;
                boolean z12 = this.b;
                pl.e3(new p0c(y0cVar, r6 ? (byte) 1 : (byte) 0));
                ld2 ld2Var = y0cVar.L;
                if (ld2Var != null) {
                    ld2Var.setVisibility(0);
                    if (!z12) {
                        ld2 ld2Var2 = y0cVar.L;
                        int e2 = ld2Var2.e2(y0cVar.P);
                        w0c w0cVar = y0cVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = ld2Var2.i7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && w0cVar != null && (checkBoxBaseArr = w0cVar.i7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    ld2 ld2Var3 = y0cVar.L;
                    ld2Var3.f6 = -1;
                    ld2Var3.invalidate();
                }
                uu1 uu1Var = y0cVar.d0;
                if (uu1Var != null) {
                    pl.e3(uu1Var);
                    y0cVar.d0 = null;
                    break;
                }
                break;
            case 20:
                ((yjc) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 21:
                ((ahc) this.c).Q(this.b);
                break;
            case 22:
                ((VideoCapturerDevice) this.c).lambda$new$0(this.b);
                break;
            case 23:
                ((VideoSource) this.c).lambda$setIsScreencast$1(this.b);
                break;
            case 24:
                ((VoIPService) this.c).lambda$startGroupCall$30(this.b);
                break;
            case 25:
                ((AudioManager) this.c).setSpeakerphoneOn(this.b);
                break;
            case 26:
                ((View) this.c).setVisibility(this.b ? 0 : 8);
                break;
            default:
                z zVar = (z) this.c;
                boolean z13 = this.b;
                if (!zVar.A && zVar.v != 0) {
                    zVar.v = 0L;
                    zVar.o.set(false);
                    zVar.U = "Widget engine stopped";
                    z8d z8dVar = zVar.R;
                    if (z8dVar != null) {
                        if (!z13) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - z8dVar.C > 60000) {
                                z8dVar.C = elapsedRealtime;
                                z8dVar.B = 0;
                            }
                            if (z8dVar.n) {
                                int i = z8dVar.B;
                                z8dVar.B = i + 1;
                                break;
                            }
                            z = false;
                            z8dVar.n();
                            if (z8dVar.d != null) {
                                fcf.j(z8dVar, z);
                            } else if (z) {
                                z8dVar.a();
                            }
                            if (!z) {
                                z8dVar.g("Widget engine stopped");
                                break;
                            }
                        } else {
                            if (z8dVar.n && z8dVar.m && !z8dVar.o) {
                                r7 = 1;
                            }
                            z8dVar.n();
                            if (r7 != 0) {
                                if (z8dVar.d == null) {
                                    z8dVar.a();
                                    break;
                                } else {
                                    fcf.j(z8dVar, true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ z98(ba8 ba8Var, int i) {
        this.a = (byte) 0;
        this.c = ba8Var;
        this.b = i;
    }

    public /* synthetic */ z98(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
