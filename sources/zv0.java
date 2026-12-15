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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zv0 extends e {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new v67(this, this, getLayoutContainer(), j);
    }

    public static void b0(LinearLayout linearLayout, TextView textView, TextView textView2, float f) {
        int i = textView != null ? textView.getPaint().getFontMetricsInt().descent : 0;
        int i2 = -textView2.getPaint().getFontMetricsInt().ascent;
        LinearLayout.LayoutParams r = x2f.r(-2, -2, 1);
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
        textView.setTextColor(getThemedColor(vxb.A6));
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
                this.actionBar.setActionBarMenuOnItemClick(new ly5(this, (byte) 9));
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                a aVar = this.actionBar;
                v67 v67Var = (v67) this.b;
                aVar.setTitle(fi6.M0(v67Var.a ? 2131743992 : 2131748353, null));
                t7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
                a.N();
                a.I = new y20(this, (byte) 16);
                a.setSearchFieldHint(fi6.M0(2131745476, null));
                a.setVisibility(8);
                e eVar = v67Var.g;
                if (v67Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    v67Var.m = frameLayout;
                    xyb.h(vxb.U6, eVar.getResourceProvider(), frameLayout);
                    oo4 b = v67Var.b();
                    v67Var.q = b;
                    v67Var.m.addView(b, -1, -1);
                    tcb c = v67Var.c();
                    v67Var.o = c;
                    v67Var.m.addView(c, -1, -1);
                    tcb a2 = v67Var.a();
                    v67Var.n = a2;
                    v67Var.m.addView(a2, x2f.c(-1.0f, -1));
                    eVar.getParentActivity();
                    lb6 lb6Var = new lb6();
                    ag9 ag9Var = new ag9(eVar.getParentActivity(), null);
                    v67Var.p = ag9Var;
                    ag9Var.setAdapter(v67Var.f);
                    v67Var.p.y1();
                    v67Var.p.setLayoutManager(lb6Var);
                    v67Var.p.setOnItemClickListener(new xk4(v67Var, (byte) 12));
                    v67Var.p.setOnScrollListener(v67Var.D);
                    xyb.J(v67Var.p, vxb.c6, eVar.getResourceProvider());
                    v67Var.m.addView(v67Var.p, -1, -1);
                    ve3 ve3Var = new ve3();
                    ve3Var.n(350L);
                    ve3Var.o(f73.h);
                    ve3Var.C = false;
                    ve3Var.m = false;
                    v67Var.p.setItemAnimator(ve3Var);
                }
                FrameLayout frameLayout2 = v67Var.m;
                a aVar2 = this.actionBar;
                ag9 ag9Var2 = v67Var.p;
                aVar2.getClass();
                aVar2.J(ag9Var2, vxb.U6, vxb.m8);
                v67Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            case 11:
                this.b = new a64(getParentActivity().getWindow(), new dy9((byte) 25));
                this.actionBar.setAddToContainer(false);
                this.hasOwnBackground = true;
                j7a j7aVar = new j7a(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                linearLayout.addView(new k7a(context), x2f.r(72, 80, 1));
                TextView c0 = c0(20, context, true);
                c0.setText(fi6.M0(2131745318, null));
                b0(linearLayout, null, c0, 41.8f);
                TextView c02 = c0(14, context, false);
                c02.setText(fi6.M0(2131745319, null));
                b0(linearLayout, c0, c02, 36.0f);
                TextView c03 = c0(14, context, false);
                c03.setText(fi6.M0(2131745321, null));
                b0(linearLayout, c02, c03, 35.0f);
                TextView c04 = c0(14, context, false);
                c04.setText(fi6.M0(2131745317, null));
                b0(linearLayout, c03, c04, 35.0f);
                TextView c05 = c0(14, context, true);
                c05.setText(fi6.M0(2131745320, null));
                b0(linearLayout, c04, c05, 35.0f);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.addView(linearLayout, x2f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
                j7aVar.addView(frameLayout3, x2f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 64.0f));
                o61 o61Var = new o61(getResourceProvider(), context, true);
                o61Var.f();
                o61Var.i(fi6.M0(2131745322, null), false, true);
                byte b2 = 23;
                o61Var.setOnClickListener(new mu8(this, b2));
                j7aVar.addView(o61Var, x2f.d(-1, 48.0f, 80, 22.0f, 0.0f, 22.0f, 16.0f));
                qn9 qn9Var = new qn9(j7aVar, b2);
                WeakHashMap weakHashMap = jrc.a;
                brc.i(j7aVar, qn9Var);
                this.fragmentView = j7aVar;
                return j7aVar;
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
                return ((gx3) this.b).a.getContext();
            case 8:
                return ((o58) this.b).getContext();
            case 12:
                return ((gca) this.b).b.getContext();
            case 14:
                return ((p4b) this.b).getContext();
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
                return ((e44) this.b).H.d1;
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
    public final hw3 getEdgeToEdgeSupportMode() {
        switch (this.a) {
            case 11:
                return hw3.c;
            default:
                return super.getEdgeToEdgeSupportMode();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View getFragmentView() {
        switch (this.a) {
            case 4:
                j14 j14Var = ((f14) this.b).y;
                Pattern pattern = j14.L1;
                return j14Var.b;
            case 5:
                return ((e44) this.b).H.r;
            case 10:
                return ((bu8) this.b).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final FrameLayout getLayoutContainer() {
        switch (this.a) {
            case 4:
                j14 j14Var = ((f14) this.b).y;
                Pattern pattern = j14.L1;
                return (FrameLayout) j14Var.b;
            case 5:
                return ((e44) this.b).H.r;
            case 10:
                return ((bu8) this.b).D2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override // org.telegram.ui.ActionBar.e, fx5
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
                return bm.X(((o58) this.b).getContext());
            case 9:
                Activity X = bm.X(((bf8) this.b).getContext());
                return X == null ? LaunchActivity.I1 : X;
            case 10:
                e eVar = ((bu8) this.b).k2;
                if (eVar != null) {
                    return eVar.getParentActivity();
                }
                return null;
            case 13:
                vda vdaVar = (vda) this.b;
                Activity ownerActivity = vdaVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.I1;
                }
                return ownerActivity == null ? bm.X(vdaVar.getContext()) : ownerActivity;
            case 14:
                for (Context context2 = ((p4b) this.b).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rxb getResourceProvider() {
        switch (this.a) {
            case 0:
                return new yv0(((zw0) this.b).e, (byte) 0);
            case 1:
                return new br5((rxb) new s83());
            case 2:
            case 6:
            case 7:
            case 10:
            case 11:
            default:
                return super.getResourceProvider();
            case 3:
                return new yv0(((d58) this.b).H0, (byte) 1);
            case 4:
                j14 j14Var = ((f14) this.b).y;
                Pattern pattern = j14.L1;
                return j14Var.H0;
            case 5:
                return ((e44) this.b).H.a2;
            case 8:
                return ((o58) this.b).h1;
            case 9:
                return new yv0(((bf8) this.b).c0, (byte) 3);
            case 12:
                return ((gca) this.b).b.s;
            case 13:
                return ((vda) this.b).H0;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new fx3(this, ((gx3) this.b).a.getContext());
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
                return !vxb.I.o();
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
                f77 f77Var = ((v67) this.b).s;
                if (f77Var == null) {
                    return true;
                }
                if (!z) {
                    return false;
                }
                f77Var.e(false);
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
                a64 a64Var = (a64) this.b;
                if (a64Var != null) {
                    a64Var.g();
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
                a64 a64Var = (a64) this.b;
                if (a64Var != null) {
                    a64Var.g();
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
                a64 a64Var = (a64) this.b;
                if (a64Var != null) {
                    a64Var.a();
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
                    ((u28) this.b).dismiss();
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
                gmb gmbVar = ((bf8) this.b).k0;
                if (gmbVar != null) {
                    gmbVar.L(eVar);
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
                gmb gmbVar = ((bf8) this.b).k0;
                if (gmbVar != null) {
                    gmbVar.t(dialog);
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
    public zv0(d58 d58Var) {
        super(null);
        this.a = (byte) 3;
        this.b = d58Var;
        this.currentAccount = d58Var.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv0(zw0 zw0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = zw0Var;
        this.currentAccount = zw0Var.N;
    }
}
