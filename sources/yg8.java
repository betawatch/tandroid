// default package

import android.content.DialogInterface;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ShareActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yg8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        d99 d99Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                ((PhotoViewer) obj).Q1 = null;
                break;
            case 1:
                gs8 gs8Var = (gs8) obj;
                mb4 mb4Var = gs8Var.i2;
                if (mb4Var != null) {
                    mb4Var.setDialogVisible(false);
                }
                gs8Var.h2.setPaused(false);
                break;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                d99 d99Var2 = privacyControlActivity.v0;
                if (!g) {
                    d99Var2.L(86);
                    privacyControlActivity.w0.e.d();
                    break;
                } else {
                    d99Var2.J(0, false, false);
                    break;
                }
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                boolean g2 = profileActivity.r0.g();
                d99 d99Var3 = profileActivity.V;
                if (!g2) {
                    d99Var3.L(86);
                    profileActivity.W.L(86);
                    wv8 wv8Var = profileActivity.a0;
                    if (wv8Var != null) {
                        tv8 i = wv8.i(14, wv8Var.a);
                        if (i != null && (d99Var = i.k) != null) {
                            d99Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    ksb ksbVar = profileActivity.N2;
                    if (ksbVar != null) {
                        ksbVar.getImageView().d();
                        break;
                    }
                } else {
                    d99Var3.J(0, false, false);
                    profileActivity.W.J(0, false, false);
                    break;
                }
                break;
            case 4:
                ul.v1((s52) obj);
                break;
            case 5:
                ((yn9) obj).P0 = null;
                break;
            case 6:
                ul.v1((l3a) obj);
                break;
            case 7:
                ((r8a) obj).w(0.0f);
                break;
            case 8:
                ShareActivity shareActivity = (ShareActivity) obj;
                int i2 = ShareActivity.b;
                if (!shareActivity.isFinishing()) {
                    shareActivity.finish();
                }
                shareActivity.a = null;
                break;
            case 9:
                ((yza) obj).run();
                break;
            case 10:
                ((di9) obj).run();
                break;
            case 11:
                dkb dkbVar = (dkb) obj;
                if (dialogInterface == dkbVar.v0) {
                    dkbVar.v0 = null;
                    dkbVar.U();
                    break;
                }
                break;
            case 12:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                themeActivity.r = null;
                themeActivity.h = null;
                themeActivity.n = null;
                break;
            case 13:
                ThemeEditorView themeEditorView = ((s) obj).d;
                themeEditorView.n = null;
                if (themeEditorView.d != null) {
                    ul.u3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
                    try {
                        themeEditorView.j.addView(themeEditorView.c, themeEditorView.i);
                        themeEditorView.e();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 14:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                twoStepVerificationActivity.getNotificationCenter().k(56, new Object[0]);
                twoStepVerificationActivity.finishFragment();
                break;
            case 15:
                ((msc) obj).u0.b();
                break;
            case 16:
                unc uncVar = (unc) obj;
                if (uncVar != null) {
                    uncVar.run();
                    break;
                }
                break;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new e2d(user));
                    break;
                }
                break;
            default:
                e2d e2dVar = (e2d) obj;
                EditTextBoldCursor editTextBoldCursor = e2dVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    ul.G3(e2dVar.I);
                    break;
                }
                break;
        }
    }
}
