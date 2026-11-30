// default package

import android.animation.ObjectAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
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
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x68(d39 d39Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = d39Var;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CheckBoxBase checkBoxBase;
        CheckBoxBase[] checkBoxBaseArr;
        CheckBoxBase checkBoxBase2;
        byte b = this.a;
        byte b2 = 1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((z68) obj).e.q0.J.F(1 - (z ? 1 : 0));
                break;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!z) {
                    photoViewer.W0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).Y3(z, true);
                break;
            case 3:
                ((FrameLayout) obj).setVisibility(z ? 4 : 0);
                break;
            case 4:
                n01.u(((lv8) obj).e.getParentActivity(), xd6.M0(z ? 2131746423 : 2131746425, null));
                break;
            case 5:
                sn9 sn9Var = (sn9) obj;
                wo9 wo9Var = sn9Var.a;
                boolean z2 = !z;
                TLObject tLObject = sn9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z2;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z2;
                }
                View view = wo9Var.Q;
                if (view != null) {
                    sn9Var.r.a = view;
                }
                sn9Var.r.f(-1, z2, true);
                View view2 = wo9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((dq9) obj).r0(z ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                gr9 gr9Var = (gr9) obj;
                gr9Var.O = z;
                gr9Var.P = gr9Var.E();
                gr9Var.Q = 0;
                gr9Var.R = 0;
                gr9Var.j.b("torch requested: enabled=" + z + ", available=" + gr9Var.E() + ", cameraId=" + gr9Var.o + ", facing=" + gr9Var.F);
                gr9Var.a();
                break;
            case 8:
                uu9 uu9Var = (uu9) obj;
                uu9Var.P.X = z ? 1.0f : 0.0f;
                uu9Var.L = true;
                uu9Var.requestLayout();
                break;
            case 9:
                yz0 yz0Var = ((jv9) obj).e;
                boolean z3 = !z;
                yz0Var.getClass();
                yz0Var.y = z3 == 1;
                break;
            case 10:
                ((rz9) obj).H.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 11:
                a6a a6aVar = (a6a) obj;
                if (!z) {
                    a6aVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                yma ymaVar = (yma) obj;
                if (!z) {
                    ymaVar.p0.setVisibility(8);
                    break;
                }
                break;
            case 13:
                wja wjaVar = (wja) obj;
                if (!z) {
                    wjaVar.W.t0.setVisibility(8);
                    break;
                }
                break;
            case 14:
                zja zjaVar = (zja) obj;
                if (!z) {
                    zjaVar.x.t0.setVisibility(8);
                    break;
                }
                break;
            case 15:
                rqa rqaVar = (rqa) obj;
                ArrayList arrayList = rqaVar.r;
                qqa qqaVar = rqaVar.n;
                if (qqaVar != null) {
                    qqaVar.K(rqaVar.f, z);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((qqa) arrayList.get(i)).K(rqaVar.f, z);
                }
                break;
            case 16:
                sqa sqaVar = (sqa) obj;
                ArrayList arrayList2 = sqaVar.r;
                qqa qqaVar2 = sqaVar.n;
                if (qqaVar2 != null) {
                    qqaVar2.K(sqaVar.o0, z);
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((qqa) arrayList2.get(i2)).K(sqaVar.o0, z);
                }
                break;
            case 17:
                ava avaVar = (ava) obj;
                if (!z) {
                    avaVar.l2.setVisibility(8);
                    break;
                }
                break;
            case 18:
                sya syaVar = (sya) obj;
                syaVar.v2(syaVar.h3, hl.T2(xd6.a0(null, null, z ? 2131750377 : 2131750374, syaVar.t1())), true);
                break;
            case 19:
                sya syaVar2 = ((bxa) obj).W;
                TL_stars.SavedStarGift y1 = syaVar2.y1(z);
                if (y1 != null) {
                    syaVar2.Z2 = true;
                    syaVar2.o2(y1, syaVar2.B2);
                } else {
                    TL_stars.TL_starGiftUnique z1 = syaVar2.z1(z);
                    if (z1 != null) {
                        syaVar2.Z2 = true;
                        syaVar2.n2(z1.slug, z1, syaVar2.B2);
                    }
                }
                syaVar2.P2 = -1;
                w21 w21Var = w21.x;
                if (w21Var != null) {
                    w21Var.c(0L, false);
                    break;
                }
                break;
            case 20:
                zh4 zh4Var = ((f6b) ((d39) obj).b).e;
                zh4Var.getClass();
                xi5 xi5Var = (xi5) zh4Var.b;
                u0f.p(xi5Var.k);
                if (z && xi5Var.m == null) {
                    xi5Var.f();
                    break;
                }
                break;
            case 21:
                ueb uebVar = (ueb) obj;
                if (!z) {
                    uebVar.u2.k1.setVisibility(8);
                    break;
                }
                break;
            case 22:
                ixb ixbVar = (ixb) obj;
                hl.d3(new axb(ixbVar, b2));
                fc2 fc2Var = ixbVar.L;
                if (fc2Var != null) {
                    fc2Var.setVisibility(0);
                    if (!z) {
                        fc2 fc2Var2 = ixbVar.L;
                        int e2 = fc2Var2.e2(ixbVar.P);
                        gxb gxbVar = ixbVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = fc2Var2.f7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && gxbVar != null && (checkBoxBaseArr = gxbVar.f7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    fc2 fc2Var3 = ixbVar.L;
                    fc2Var3.c6 = -1;
                    fc2Var3.invalidate();
                }
                vt1 vt1Var = ixbVar.d0;
                if (vt1Var != null) {
                    hl.d3(vt1Var);
                    ixbVar.d0 = null;
                    break;
                }
                break;
            case 23:
                ((ggc) obj).a(null, Boolean.valueOf(z));
                break;
            case 24:
                ((jdc) obj).Q(z);
                break;
            case 25:
                ((VideoCapturerDevice) obj).lambda$new$0(z);
                break;
            case 26:
                ((VideoSource) obj).lambda$setIsScreencast$1(z);
                break;
            case 27:
                ((VoIPService) obj).lambda$startGroupCall$30(z);
                break;
            case 28:
                ((AudioManager) obj).setSpeakerphoneOn(z);
                break;
            default:
                ((View) obj).setVisibility(z ? 0 : 8);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ x68(z68 z68Var, int i) {
        this.a = (byte) 0;
        this.c = z68Var;
        this.b = i;
    }

    public /* synthetic */ x68(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
