// default package

import android.content.DialogInterface;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.t;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ShareActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vc8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        n39 n39Var;
        WeakReference weakReference;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                ((PhotoViewer) obj).T1 = null;
                break;
            case 1:
                sn8 sn8Var = (sn8) obj;
                g94 g94Var = sn8Var.l2;
                if (g94Var != null) {
                    g94Var.setDialogVisible(false);
                }
                sn8Var.k2.setPaused(false);
                break;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.x0.g();
                n39 n39Var2 = privacyControlActivity.y0;
                if (!g) {
                    n39Var2.L(86);
                    privacyControlActivity.z0.e.d();
                    break;
                } else {
                    n39Var2.J(0, false, false);
                    break;
                }
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                boolean g2 = profileActivity.u0.g();
                n39 n39Var3 = profileActivity.Y;
                if (!g2) {
                    n39Var3.L(86);
                    profileActivity.Z.L(86);
                    ar8 ar8Var = profileActivity.d0;
                    if (ar8Var != null) {
                        xq8 i = ar8.i(14, ar8Var.a);
                        if (i != null && (n39Var = i.k) != null) {
                            n39Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    wre wreVar = profileActivity.Q2;
                    if (wreVar != null) {
                        wreVar.getImageView().d();
                        break;
                    }
                } else {
                    n39Var3.J(0, false, false);
                    profileActivity.Z.J(0, false, false);
                    break;
                }
                break;
            case 4:
                pm.x1((k51) obj);
                break;
            case 5:
                ((ch9) obj).S0 = null;
                break;
            case 6:
                pm.x1((k51) obj);
                break;
            case 7:
                ((d1a) obj).v(0.0f);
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
                ((npa) obj).run();
                break;
            case 10:
                ((zb9) obj).run();
                break;
            case 11:
                v9b v9bVar = (v9b) obj;
                if (dialogInterface == v9bVar.y0) {
                    v9bVar.y0 = null;
                    v9bVar.U();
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
                ThemeEditorView themeEditorView = ((t) obj).d;
                themeEditorView.n = null;
                if (themeEditorView.d != null) {
                    pm.x3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                yif yifVar = (yif) obj;
                yifVar.l = false;
                if (ajf.b != null && (weakReference = ajf.e) != null && weakReference.get() == yifVar) {
                    ajf.b.e = null;
                    break;
                }
                break;
            case 16:
                ((ktf) obj).x0.b();
                break;
            case 17:
                fpf fpfVar = (fpf) obj;
                if (fpfVar != null) {
                    fpfVar.run();
                    break;
                }
                break;
            case 18:
                w8d w8dVar = (w8d) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new b3g(w8dVar));
                    break;
                }
                break;
            case 19:
                jcd jcdVar = (jcd) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    b3g b3gVar = new b3g(jcdVar.address);
                    b3gVar.I0(jcdVar.domain);
                    T2.presentFragment(b3gVar);
                    break;
                }
                break;
            case 20:
                hcd hcdVar = (hcd) obj;
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(new b3g(hcdVar.address));
                    break;
                }
                break;
            default:
                b3g b3gVar2 = (b3g) obj;
                EditTextBoldCursor editTextBoldCursor = b3gVar2.L;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    pm.J3(b3gVar2.L);
                    break;
                }
                break;
        }
    }
}
