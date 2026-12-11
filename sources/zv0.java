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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zv0 extends e {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new a67(this, this, getLayoutContainer(), j);
    }

    public static void b0(LinearLayout linearLayout, TextView textView, TextView textView2, float f) {
        int i = textView != null ? textView.getPaint().getFontMetricsInt().descent : 0;
        int i2 = -textView2.getPaint().getFontMetricsInt().ascent;
        LinearLayout.LayoutParams r = b1f.r(-2, -2, 1);
        r.topMargin = (Math.round(am.O(f)) - i) - i2;
        linearLayout.addView(textView2, r);
    }

    public static e d0(e eVar) {
        if (!(eVar instanceof hw1)) {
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
        textView.setTextColor(getThemedColor(jwb.G6));
        if (z) {
            textView.setTypeface(am.o());
        }
        textView.setGravity(1);
        textView.setIncludeFontPadding(false);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        textView.setLineSpacing(am.M(19.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent), 1.0f);
        return textView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 9));
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                a aVar = this.actionBar;
                a67 a67Var = (a67) this.b;
                aVar.setTitle(jh6.M0(a67Var.a ? 2131744008 : 2131748362, null));
                t7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
                a.N();
                a.I = new y20(this, (byte) 16);
                a.setSearchFieldHint(jh6.M0(2131745492, null));
                a.setVisibility(8);
                e eVar = a67Var.g;
                if (a67Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    a67Var.m = frameLayout;
                    hxb.h(jwb.a7, eVar.getResourceProvider(), frameLayout);
                    ao4 b = a67Var.b();
                    a67Var.q = b;
                    a67Var.m.addView(b, -1, -1);
                    gbb c = a67Var.c();
                    a67Var.o = c;
                    a67Var.m.addView(c, -1, -1);
                    gbb a2 = a67Var.a();
                    a67Var.n = a2;
                    a67Var.m.addView(a2, b1f.c(-1.0f, -1));
                    eVar.getParentActivity();
                    pa6 pa6Var = new pa6();
                    ye9 ye9Var = new ye9(eVar.getParentActivity(), null);
                    a67Var.p = ye9Var;
                    ye9Var.setAdapter(a67Var.f);
                    a67Var.p.y1();
                    a67Var.p.setLayoutManager(pa6Var);
                    a67Var.p.setOnItemClickListener(new lk4(a67Var, (byte) 12));
                    a67Var.p.setOnScrollListener(a67Var.D);
                    hxb.J(a67Var.p, jwb.i6, eVar.getResourceProvider());
                    a67Var.m.addView(a67Var.p, -1, -1);
                    he3 he3Var = new he3();
                    he3Var.n(350L);
                    he3Var.o(r63.h);
                    he3Var.C = false;
                    he3Var.m = false;
                    a67Var.p.setItemAnimator(he3Var);
                }
                FrameLayout frameLayout2 = a67Var.m;
                a aVar2 = this.actionBar;
                ye9 ye9Var2 = a67Var.p;
                aVar2.getClass();
                aVar2.J(ye9Var2, jwb.a7, jwb.s8);
                a67Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            case 11:
                byte b2 = 24;
                this.b = new m54(getParentActivity().getWindow(), new xw9((byte) 24));
                this.actionBar.setAddToContainer(false);
                this.hasOwnBackground = true;
                f6a f6aVar = new f6a(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                linearLayout.addView(new g6a(context), b1f.r(72, 80, 1));
                TextView c0 = c0(20, context, true);
                c0.setText(jh6.M0(2131745334, null));
                b0(linearLayout, null, c0, 41.8f);
                TextView c02 = c0(14, context, false);
                c02.setText(jh6.M0(2131745335, null));
                b0(linearLayout, c0, c02, 36.0f);
                TextView c03 = c0(14, context, false);
                c03.setText(jh6.M0(2131745337, null));
                b0(linearLayout, c02, c03, 35.0f);
                TextView c04 = c0(14, context, false);
                c04.setText(jh6.M0(2131745333, null));
                b0(linearLayout, c03, c04, 35.0f);
                TextView c05 = c0(14, context, true);
                c05.setText(jh6.M0(2131745336, null));
                b0(linearLayout, c04, c05, 35.0f);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.addView(linearLayout, b1f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
                f6aVar.addView(frameLayout3, b1f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 64.0f));
                l61 l61Var = new l61(getResourceProvider(), context, true);
                l61Var.f();
                l61Var.i(jh6.M0(2131745338, null), false, true);
                l61Var.setOnClickListener(new mt8(this, b2));
                f6aVar.addView(l61Var, b1f.d(-1, 48.0f, 80, 22.0f, 0.0f, 22.0f, 16.0f));
                hj9 hj9Var = new hj9(f6aVar, b2);
                WeakHashMap weakHashMap = qpc.a;
                ipc.i(f6aVar, hj9Var);
                this.fragmentView = f6aVar;
                return f6aVar;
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
                return ((sw3) this.b).a.getContext();
            case 8:
                return ((m48) this.b).getContext();
            case 12:
                return ((cba) this.b).b.getContext();
            case 14:
                return ((d3b) this.b).getContext();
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
                return ((q34) this.b).H.d1;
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
    public final tv3 getEdgeToEdgeSupportMode() {
        switch (this.a) {
            case 11:
                return tv3.c;
            default:
                return super.getEdgeToEdgeSupportMode();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View getFragmentView() {
        switch (this.a) {
            case 4:
                w04 w04Var = ((s04) this.b).y;
                Pattern pattern = w04.L1;
                return w04Var.b;
            case 5:
                return ((q34) this.b).H.r;
            case 10:
                return ((bt8) this.b).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final FrameLayout getLayoutContainer() {
        switch (this.a) {
            case 4:
                w04 w04Var = ((s04) this.b).y;
                Pattern pattern = w04.L1;
                return (FrameLayout) w04Var.b;
            case 5:
                return ((q34) this.b).H.r;
            case 10:
                return ((bt8) this.b).D2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override // org.telegram.ui.ActionBar.e, jw5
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
                return am.X(((m48) this.b).getContext());
            case 9:
                Activity X = am.X(((zd8) this.b).getContext());
                return X == null ? LaunchActivity.I1 : X;
            case 10:
                e eVar = ((bt8) this.b).k2;
                if (eVar != null) {
                    return eVar.getParentActivity();
                }
                return null;
            case 13:
                rca rcaVar = (rca) this.b;
                Activity ownerActivity = rcaVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.I1;
                }
                return ownerActivity == null ? am.X(rcaVar.getContext()) : ownerActivity;
            case 14:
                for (Context context2 = ((d3b) this.b).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ewb getResourceProvider() {
        switch (this.a) {
            case 0:
                return new yv0(((zw0) this.b).e, (byte) 0);
            case 1:
                return new gq5((ewb) new e83());
            case 2:
            case 6:
            case 7:
            case 10:
            case 11:
            default:
                return super.getResourceProvider();
            case 3:
                return new yv0(((a48) this.b).H0, (byte) 1);
            case 4:
                w04 w04Var = ((s04) this.b).y;
                Pattern pattern = w04.L1;
                return w04Var.H0;
            case 5:
                return ((q34) this.b).H.a2;
            case 8:
                return ((m48) this.b).g1;
            case 9:
                return new yv0(((zd8) this.b).b0, (byte) 3);
            case 12:
                return ((cba) this.b).b.s;
            case 13:
                return ((rca) this.b).H0;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new rw3(this, ((sw3) this.b).a.getContext());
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
                return !jwb.I.o();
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
                k67 k67Var = ((a67) this.b).s;
                if (k67Var == null) {
                    return true;
                }
                if (!z) {
                    return false;
                }
                k67Var.e(false);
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
                m54 m54Var = (m54) this.b;
                if (m54Var != null) {
                    m54Var.g();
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
                m54 m54Var = (m54) this.b;
                if (m54Var != null) {
                    m54Var.g();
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
                m54 m54Var = (m54) this.b;
                if (m54Var != null) {
                    m54Var.a();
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
                    ((s18) this.b).dismiss();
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
                ukb ukbVar = ((zd8) this.b).j0;
                if (ukbVar != null) {
                    ukbVar.L(eVar);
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
                ukb ukbVar = ((zd8) this.b).j0;
                if (ukbVar != null) {
                    ukbVar.u(dialog);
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
    public zv0(a48 a48Var) {
        super(null);
        this.a = (byte) 3;
        this.b = a48Var;
        this.currentAccount = a48Var.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv0(zw0 zw0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = zw0Var;
        this.currentAccount = zw0Var.N;
    }
}
