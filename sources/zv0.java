// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zv0 extends e {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new z67(this, this, getLayoutContainer(), j);
    }

    public static void b0(LinearLayout linearLayout, TextView textView, TextView textView2, float f) {
        int i = textView != null ? textView.getPaint().getFontMetricsInt().descent : 0;
        int i2 = -textView2.getPaint().getFontMetricsInt().ascent;
        LinearLayout.LayoutParams r = j3f.r(-2, -2, 1);
        r.topMargin = (Math.round(bm.O(f)) - i) - i2;
        linearLayout.addView(textView2, r);
    }

    public static e d0(e eVar) {
        if (!(eVar instanceof gw1)) {
            return eVar;
        }
        Bundle arguments = eVar.getArguments();
        if (arguments == null) {
            return eVar;
        }
        long j = arguments.getLong("user_id", 0L);
        if (j != 777000 && j != 489000) {
            return eVar;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 15) ? eVar : new zv0((Bundle) null);
    }

    public final TextView c0(int i, Context context, boolean z) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, i);
        textView.setTextColor(getThemedColor(eyb.A6));
        if (z) {
            textView.setTypeface(bm.o());
        }
        textView.setGravity(1);
        textView.setIncludeFontPadding(false);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        textView.setLineSpacing(bm.M(19.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent), 1.0f);
        return textView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new oy5(this, (byte) 9));
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                a aVar = this.actionBar;
                z67 z67Var = (z67) this.b;
                aVar.setTitle(ii6.M0(z67Var.a ? 2131743992 : 2131748353, null));
                t7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
                a.N();
                a.I = new y20(this, (byte) 16);
                a.setSearchFieldHint(ii6.M0(2131745476, null));
                a.setVisibility(8);
                e eVar = z67Var.g;
                if (z67Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    z67Var.m = frameLayout;
                    gzb.h(eyb.U6, eVar.getResourceProvider(), frameLayout);
                    ro4 b = z67Var.b();
                    z67Var.q = b;
                    z67Var.m.addView(b, -1, -1);
                    xcb c = z67Var.c();
                    z67Var.o = c;
                    z67Var.m.addView(c, -1, -1);
                    xcb a2 = z67Var.a();
                    z67Var.n = a2;
                    z67Var.m.addView(a2, j3f.c(-1.0f, -1));
                    eVar.getParentActivity();
                    ob6 ob6Var = new ob6();
                    eg9 eg9Var = new eg9(eVar.getParentActivity(), null);
                    z67Var.p = eg9Var;
                    eg9Var.setAdapter(z67Var.f);
                    z67Var.p.y1();
                    z67Var.p.setLayoutManager(ob6Var);
                    z67Var.p.setOnItemClickListener(new al4(z67Var, (byte) 12));
                    z67Var.p.setOnScrollListener(z67Var.D);
                    gzb.J(z67Var.p, eyb.c6, eVar.getResourceProvider());
                    z67Var.m.addView(z67Var.p, -1, -1);
                    ve3 ve3Var = new ve3();
                    ve3Var.n(350L);
                    ve3Var.o(f73.h);
                    ve3Var.C = false;
                    ve3Var.m = false;
                    z67Var.p.setItemAnimator(ve3Var);
                }
                FrameLayout frameLayout2 = z67Var.m;
                a aVar2 = this.actionBar;
                eg9 eg9Var2 = z67Var.p;
                aVar2.getClass();
                aVar2.J(eg9Var2, eyb.U6, eyb.m8);
                z67Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            case 11:
                this.b = new d64(getParentActivity().getWindow(), new hy9((byte) 25));
                this.actionBar.setAddToContainer(false);
                this.hasOwnBackground = true;
                n7a n7aVar = new n7a(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                linearLayout.addView(new o7a(context), j3f.r(72, 80, 1));
                TextView c0 = c0(20, context, true);
                c0.setText(ii6.M0(2131745318, null));
                b0(linearLayout, null, c0, 41.8f);
                TextView c02 = c0(14, context, false);
                c02.setText(ii6.M0(2131745319, null));
                b0(linearLayout, c0, c02, 36.0f);
                TextView c03 = c0(14, context, false);
                c03.setText(ii6.M0(2131745321, null));
                b0(linearLayout, c02, c03, 35.0f);
                TextView c04 = c0(14, context, false);
                c04.setText(ii6.M0(2131745317, null));
                b0(linearLayout, c03, c04, 35.0f);
                TextView c05 = c0(14, context, true);
                c05.setText(ii6.M0(2131745320, null));
                b0(linearLayout, c04, c05, 35.0f);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.addView(linearLayout, j3f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
                n7aVar.addView(frameLayout3, j3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 64.0f));
                o61 o61Var = new o61(getResourceProvider(), context, true);
                o61Var.f();
                o61Var.i(ii6.M0(2131745322, null), false, true);
                byte b2 = 23;
                o61Var.setOnClickListener(new qu8(this, b2));
                n7aVar.addView(o61Var, j3f.d(-1, 48.0f, 80, 22.0f, 0.0f, 22.0f, 16.0f));
                un9 un9Var = new un9(n7aVar, b2);
                WeakHashMap weakHashMap = trc.a;
                lrc.i(n7aVar, un9Var);
                this.fragmentView = n7aVar;
                return n7aVar;
            default:
                return super.createView(context);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        switch (this.a) {
            case 11:
                return false;
            default:
                return super.drawEdgeNavigationBar();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        switch (this.a) {
            case 2:
                return ((jx3) this.b).a.getContext();
            case 8:
                return ((s58) this.b).getContext();
            case 12:
                return ((kca) this.b).b.getContext();
            case 14:
                return ((t4b) this.b).getContext();
            default:
                return super.getContext();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        switch (this.a) {
            case 2:
                return this.currentAccount;
            case 3:
            case 6:
            case 7:
            case 9:
            case 11:
            case 13:
            default:
                return super.getCurrentAccount();
            case 4:
                return this.currentAccount;
            case 5:
                return ((h44) this.b).H.d1;
            case 8:
                return this.currentAccount;
            case 10:
                return this.currentAccount;
            case 12:
                return this.currentAccount;
            case 14:
                return this.currentAccount;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kw3 getEdgeToEdgeSupportMode() {
        switch (this.a) {
            case 11:
                return kw3.c;
            default:
                return super.getEdgeToEdgeSupportMode();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View getFragmentView() {
        switch (this.a) {
            case 4:
                m14 m14Var = ((i14) this.b).y;
                Pattern pattern = m14.L1;
                return m14Var.b;
            case 5:
                return ((h44) this.b).H.r;
            case 10:
                return ((fu8) this.b).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final FrameLayout getLayoutContainer() {
        switch (this.a) {
            case 4:
                m14 m14Var = ((i14) this.b).y;
                Pattern pattern = m14.L1;
                return (FrameLayout) m14Var.b;
            case 5:
                return ((h44) this.b).H.r;
            case 10:
                return ((fu8) this.b).D2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        switch (this.a) {
            case 0:
                return ((zw0) this.b).a0;
            case 1:
                return ((e) this.b).getParentActivity();
            case 2:
                for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                    if (context instanceof Activity) {
                        return (Activity) context;
                    }
                }
                return null;
            case 3:
                return LaunchActivity.I1;
            case 4:
            case 5:
            case 6:
            case 7:
            case 11:
            case 12:
            default:
                return super.getParentActivity();
            case 8:
                return bm.X(((s58) this.b).getContext());
            case 9:
                Activity X = bm.X(((ff8) this.b).getContext());
                return X == null ? LaunchActivity.I1 : X;
            case 10:
                e eVar = ((fu8) this.b).k2;
                if (eVar != null) {
                    return eVar.getParentActivity();
                }
                return null;
            case 13:
                zda zdaVar = (zda) this.b;
                Activity ownerActivity = zdaVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.I1;
                }
                return ownerActivity == null ? bm.X(zdaVar.getContext()) : ownerActivity;
            case 14:
                for (Context context2 = ((t4b) this.b).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ayb getResourceProvider() {
        switch (this.a) {
            case 0:
                return new yv0(((zw0) this.b).e, (byte) 0);
            case 1:
                return new er5((ayb) new s83());
            case 2:
            case 6:
            case 7:
            case 10:
            case 11:
            default:
                return super.getResourceProvider();
            case 3:
                return new yv0(((h58) this.b).H0, (byte) 1);
            case 4:
                m14 m14Var = ((i14) this.b).y;
                Pattern pattern = m14.L1;
                return m14Var.H0;
            case 5:
                return ((h44) this.b).H.a2;
            case 8:
                return ((s58) this.b).h1;
            case 9:
                return new yv0(((ff8) this.b).c0, (byte) 3);
            case 12:
                return ((kca) this.b).b.s;
            case 13:
                return ((zda) this.b).H0;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new ix3(this, ((jx3) this.b).a.getContext());
            default:
                return super.getVisibleDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        switch (this.a) {
            case 0:
            case 1:
            case 3:
            case 9:
                return false;
            case 11:
                return !eyb.I.o();
            default:
                return super.isLightStatusBar();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        switch (this.a) {
            case 11:
                return true;
            default:
                return super.isSupportEdgeToEdge();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        switch (this.a) {
            case 6:
                j77 j77Var = ((z67) this.b).s;
                if (j77Var == null) {
                    return true;
                }
                if (!z) {
                    return false;
                }
                j77Var.e(false);
                return false;
            default:
                return super.onBackPressed(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        switch (this.a) {
            case 11:
                super.onFragmentDestroy();
                d64 d64Var = (d64) this.b;
                if (d64Var != null) {
                    d64Var.g();
                    break;
                }
                break;
            default:
                super.onFragmentDestroy();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        switch (this.a) {
            case 11:
                super.onPause();
                d64 d64Var = (d64) this.b;
                if (d64Var != null) {
                    d64Var.g();
                    break;
                }
                break;
            default:
                super.onPause();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        switch (this.a) {
            case 11:
                super.onResume();
                d64 d64Var = (d64) this.b;
                if (d64Var != null) {
                    d64Var.a();
                    break;
                }
                break;
            default:
                super.onResume();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        switch (this.a) {
            case 7:
                if (z && z2) {
                    ((z28) this.b).dismiss();
                    break;
                }
                break;
            default:
                super.onTransitionAnimationEnd(z, z2);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(e eVar) {
        switch (this.a) {
            case 1:
                return false;
            case 8:
                e Q = LaunchActivity.Q();
                if (Q == null) {
                    return false;
                }
                kh0 kh0Var = new kh0();
                kh0Var.a = true;
                Q.showAsSheet(eVar, kh0Var);
                return true;
            case 9:
                qmb qmbVar = ((ff8) this.b).k0;
                if (qmbVar != null) {
                    qmbVar.L(eVar);
                }
                return true;
            default:
                return super.presentFragment(eVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        switch (this.a) {
            case 0:
                dialog.show();
                return dialog;
            case 3:
                dialog.show();
                return dialog;
            case 9:
                qmb qmbVar = ((ff8) this.b).k0;
                if (qmbVar != null) {
                    qmbVar.t(dialog);
                } else if (dialog != null) {
                    dialog.show();
                }
                return dialog;
            case 10:
                dialog.show();
                return dialog;
            case 14:
                dialog.show();
                return dialog;
            default:
                return super.showDialog(dialog);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zv0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zv0(Bundle bundle) {
        super(bundle);
        this.a = (byte) 11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv0(h58 h58Var) {
        super(null);
        this.a = (byte) 3;
        this.b = h58Var;
        this.currentAccount = h58Var.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv0(zw0 zw0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = zw0Var;
        this.currentAccount = zw0Var.N;
    }
}
