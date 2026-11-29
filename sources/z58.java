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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z58(e29 e29Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = e29Var;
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
                ((b68) obj).e.q0.J.F(1 - (z ? 1 : 0));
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
                RectF rectF = ProfileActivity.e7;
                ((ProfileActivity) obj).c4(z, true);
                break;
            case 3:
                ((FrameLayout) obj).setVisibility(z ? 4 : 0);
                break;
            case 4:
                m11.u(((lu8) obj).e.getParentActivity(), nd6.M0(z ? 2131746399 : 2131746401, null));
                break;
            case 5:
                vm9 vm9Var = (vm9) obj;
                zn9 zn9Var = vm9Var.a;
                boolean z2 = !z;
                TLObject tLObject = vm9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z2;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z2;
                }
                View view = zn9Var.Q;
                if (view != null) {
                    vm9Var.r.a = view;
                }
                vm9Var.r.f(-1, z2, true);
                View view2 = zn9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((fp9) obj).p0(z ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                iq9 iq9Var = (iq9) obj;
                iq9Var.O = z;
                iq9Var.P = iq9Var.E();
                iq9Var.Q = 0;
                iq9Var.R = 0;
                iq9Var.j.b("torch requested: enabled=" + z + ", available=" + iq9Var.E() + ", cameraId=" + iq9Var.o + ", facing=" + iq9Var.F);
                iq9Var.a();
                break;
            case 8:
                vt9 vt9Var = (vt9) obj;
                vt9Var.P.X = z ? 1.0f : 0.0f;
                vt9Var.L = true;
                vt9Var.requestLayout();
                break;
            case 9:
                x01 x01Var = ((ku9) obj).e;
                boolean z3 = !z;
                x01Var.getClass();
                x01Var.y = z3 == 1;
                break;
            case 10:
                ((sy9) obj).H.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 11:
                a5a a5aVar = (a5a) obj;
                if (!z) {
                    a5aVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                zla zlaVar = (zla) obj;
                if (!z) {
                    zlaVar.p0.setVisibility(8);
                    break;
                }
                break;
            case 13:
                xia xiaVar = (xia) obj;
                if (!z) {
                    xiaVar.W.t0.setVisibility(8);
                    break;
                }
                break;
            case 14:
                aja ajaVar = (aja) obj;
                if (!z) {
                    ajaVar.x.t0.setVisibility(8);
                    break;
                }
                break;
            case 15:
                rpa rpaVar = (rpa) obj;
                ArrayList arrayList = rpaVar.r;
                qpa qpaVar = rpaVar.n;
                if (qpaVar != null) {
                    qpaVar.L(rpaVar.f, z);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((qpa) arrayList.get(i)).L(rpaVar.f, z);
                }
                break;
            case 16:
                spa spaVar = (spa) obj;
                ArrayList arrayList2 = spaVar.r;
                qpa qpaVar2 = spaVar.n;
                if (qpaVar2 != null) {
                    qpaVar2.L(spaVar.o0, z);
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((qpa) arrayList2.get(i2)).L(spaVar.o0, z);
                }
                break;
            case 17:
                bua buaVar = (bua) obj;
                if (!z) {
                    buaVar.l2.setVisibility(8);
                    break;
                }
                break;
            case 18:
                sxa sxaVar = (sxa) obj;
                sxaVar.v2(sxaVar.h3, hm.S2(nd6.a0(null, null, z ? 2131750353 : 2131750350, sxaVar.t1())), true);
                break;
            case 19:
                sxa sxaVar2 = ((awa) obj).W;
                TL_stars.SavedStarGift y1 = sxaVar2.y1(z);
                if (y1 != null) {
                    sxaVar2.Z2 = true;
                    sxaVar2.o2(y1, sxaVar2.B2);
                } else {
                    TL_stars.TL_starGiftUnique z1 = sxaVar2.z1(z);
                    if (z1 != null) {
                        sxaVar2.Z2 = true;
                        sxaVar2.n2(z1.slug, z1, sxaVar2.B2);
                    }
                }
                sxaVar2.P2 = -1;
                v31 v31Var = v31.x;
                if (v31Var != null) {
                    v31Var.c(0L, false);
                    break;
                }
                break;
            case 20:
                ci4 ci4Var = ((g5b) ((e29) obj).b).e;
                ci4Var.getClass();
                oi5 oi5Var = (oi5) ci4Var.b;
                kze.p(oi5Var.k);
                if (z && oi5Var.m == null) {
                    oi5Var.f();
                    break;
                }
                break;
            case 21:
                wdb wdbVar = (wdb) obj;
                if (!z) {
                    wdbVar.u2.k1.setVisibility(8);
                    break;
                }
                break;
            case 22:
                lwb lwbVar = (lwb) obj;
                hm.c3(new ewb(lwbVar, b2));
                bd2 bd2Var = lwbVar.L;
                if (bd2Var != null) {
                    bd2Var.setVisibility(0);
                    if (!z) {
                        bd2 bd2Var2 = lwbVar.L;
                        int e2 = bd2Var2.e2(lwbVar.P);
                        jwb jwbVar = lwbVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = bd2Var2.f7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && jwbVar != null && (checkBoxBaseArr = jwbVar.f7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    bd2 bd2Var3 = lwbVar.L;
                    bd2Var3.c6 = -1;
                    bd2Var3.invalidate();
                }
                su1 su1Var = lwbVar.d0;
                if (su1Var != null) {
                    hm.c3(su1Var);
                    lwbVar.d0 = null;
                    break;
                }
                break;
            case 23:
                ((kfc) obj).a(null, Boolean.valueOf(z));
                break;
            case 24:
                ((ncc) obj).Q(z);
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
    public /* synthetic */ z58(b68 b68Var, int i) {
        this.a = (byte) 0;
        this.c = b68Var;
        this.b = i;
    }

    public /* synthetic */ z58(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
