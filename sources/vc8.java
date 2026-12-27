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
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vc8(qs8 qs8Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = qs8Var;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CheckBoxBase checkBoxBase;
        CheckBoxBase[] checkBoxBaseArr;
        CheckBoxBase checkBoxBase2;
        r6 = null;
        r6 = null;
        Object[] objArr = null;
        r6 = false;
        boolean z = false;
        byte b = 1;
        switch (this.a) {
            case 0:
                sd8 sd8Var = (sd8) this.c;
                if (!this.b) {
                    sd8Var.B0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                ((kk8) this.c).e.t0.M.E(1 - (this.b ? 1 : 0));
                break;
            case 2:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z2 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!z2) {
                    photoViewer.Z0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                boolean z3 = this.b;
                RectF rectF = ProfileActivity.o7;
                profileActivity.w4(z3, true);
                break;
            case 4:
                ((FrameLayout) this.c).setVisibility(this.b ? 4 : 0);
                break;
            case 5:
                g31.u(((b99) this.c).e.getParentActivity(), qo6.M0(this.b ? 2131746268 : 2131746270, null));
                break;
            case 6:
                i1a i1aVar = (i1a) this.c;
                m2a m2aVar = i1aVar.a;
                boolean z4 = !this.b;
                TLObject tLObject = i1aVar.K;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = m2aVar.Q;
                if (view != null) {
                    i1aVar.r.a = view;
                }
                i1aVar.r.f(-1, z4, true);
                View view2 = m2aVar.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 7:
                ((s3a) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 8:
                x8a x8aVar = (x8a) this.c;
                x8aVar.S.a0 = this.b ? 1.0f : 0.0f;
                x8aVar.O = true;
                x8aVar.requestLayout();
                break;
            case 9:
                l9a l9aVar = (l9a) this.c;
                boolean z5 = this.b;
                q21 q21Var = l9aVar.e;
                boolean z6 = !z5;
                q21Var.getClass();
                q21Var.y = z6;
                break;
            case 10:
                nka nkaVar = (nka) this.c;
                if (!this.b) {
                    nkaVar.setVisibility(8);
                    break;
                }
                break;
            case 11:
                c4b c4bVar = (c4b) this.c;
                c4bVar.v("permission result: " + this.b);
                if (c4bVar.r()) {
                    c4bVar.d("permission_result", true);
                    break;
                } else {
                    c4bVar.u(null);
                    break;
                }
            case 12:
                b6b b6bVar = (b6b) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = b6bVar.r;
                a6b a6bVar = b6bVar.n;
                if (a6bVar != null) {
                    a6bVar.Q(b6bVar.f, z7);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((a6b) arrayList.get(i)).Q(b6bVar.f, z7);
                }
                break;
            case 13:
                c6b c6bVar = (c6b) this.c;
                boolean z8 = this.b;
                ArrayList arrayList2 = c6bVar.r;
                a6b a6bVar2 = c6bVar.n;
                if (a6bVar2 != null) {
                    a6bVar2.Q(c6bVar.c0, z8);
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((a6b) arrayList2.get(i2)).Q(c6bVar.c0, z8);
                }
                break;
            case 14:
                iab iabVar = (iab) this.c;
                if (!this.b) {
                    iabVar.k2.setVisibility(8);
                    break;
                }
                break;
            case 15:
                geb gebVar = (geb) this.c;
                gebVar.x2(gebVar.n3, an.X2(qo6.a0(null, null, this.b ? 2131750304 : 2131750301, gebVar.r1())), true);
                break;
            case 16:
                lcb lcbVar = (lcb) this.c;
                boolean z9 = this.b;
                geb gebVar2 = lcbVar.c0;
                TL_stars.SavedStarGift w1 = gebVar2.w1(z9);
                if (w1 != null) {
                    gebVar2.f3 = true;
                    gebVar2.n2(w1, gebVar2.D2);
                } else {
                    TL_stars.TL_starGiftUnique x1 = gebVar2.x1(z9);
                    if (x1 != null) {
                        gebVar2.f3 = true;
                        gebVar2.m2(x1.slug, x1, gebVar2.D2);
                    }
                }
                gebVar2.T2 = -1;
                q51 q51Var = q51.x;
                if (q51Var != null) {
                    q51Var.c(0L, false);
                    break;
                }
                break;
            case 17:
                qs8 qs8Var = (qs8) this.c;
                boolean z10 = this.b;
                zo4 zo4Var = (zo4) ((s26) qs8Var.b).f;
                zo4Var.getClass();
                ws5 ws5Var = (ws5) zo4Var.b;
                i4h.q(ws5Var.k);
                if (z10 && ws5Var.m == null) {
                    ws5Var.f();
                    break;
                }
                break;
            case 18:
                qub qubVar = (qub) this.c;
                if (!this.b) {
                    qubVar.k2.n1.setVisibility(8);
                    break;
                }
                break;
            case 19:
                nxd nxdVar = (nxd) this.c;
                boolean z11 = this.b;
                an.h3(new hxd(nxdVar, b));
                wf2 wf2Var = nxdVar.O;
                if (wf2Var != null) {
                    wf2Var.setVisibility(0);
                    if (!z11) {
                        wf2 wf2Var2 = nxdVar.O;
                        int j2 = wf2Var2.j2(nxdVar.S);
                        mxd mxdVar = nxdVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = wf2Var2.n7;
                        if (checkBoxBaseArr2 != null && j2 >= 0 && j2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[j2]) != null && mxdVar != null && (checkBoxBaseArr = mxdVar.n7) != null && j2 >= 0 && j2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[j2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    wf2 wf2Var3 = nxdVar.O;
                    wf2Var3.i6 = -1;
                    wf2Var3.invalidate();
                }
                jw1 jw1Var = nxdVar.g0;
                if (jw1Var != null) {
                    an.h3(jw1Var);
                    nxdVar.g0 = null;
                    break;
                }
                break;
            case 20:
                ((jhe) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 21:
                ((wde) this.c).Q(this.b);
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
                boolean z12 = this.b;
                if (!zVar.A && zVar.v != 0) {
                    zVar.v = 0L;
                    zVar.o.set(false);
                    zVar.U = "Widget engine stopped";
                    b8f b8fVar = zVar.R;
                    if (b8fVar != null) {
                        if (z12) {
                            if (b8fVar.n && b8fVar.m && !b8fVar.o) {
                                objArr = 1;
                            }
                            b8fVar.n();
                            if (objArr != null) {
                                if (b8fVar.d != null) {
                                    q7f.b(b8fVar, true);
                                    break;
                                } else {
                                    b8fVar.a();
                                    break;
                                }
                            }
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - b8fVar.C > 60000) {
                                b8fVar.C = elapsedRealtime;
                                b8fVar.B = 0;
                            }
                            if (b8fVar.n) {
                                int i3 = b8fVar.B;
                                b8fVar.B = i3 + 1;
                                if (i3 < 2) {
                                    z = true;
                                }
                            }
                            b8fVar.n();
                            if (b8fVar.d != null) {
                                q7f.b(b8fVar, z);
                            } else if (z) {
                                b8fVar.a();
                            }
                            if (!z) {
                                b8fVar.g("Widget engine stopped");
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vc8(kk8 kk8Var, int i) {
        this.a = (byte) 1;
        this.c = kk8Var;
        this.b = i;
    }

    public /* synthetic */ vc8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
