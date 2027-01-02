// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w1b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i2b b;

    public /* synthetic */ w1b(i2b i2bVar, byte b) {
        this.a = b;
        this.b = i2bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        uzc uzcVar;
        sja sjaVar;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 7;
        byte b4 = 4;
        i2b i2bVar = this.b;
        switch (b) {
            case 0:
                i2bVar.dismiss();
                break;
            case 1:
                ut6 e0 = ut6.e0(i2bVar.a);
                jpd jpdVar = i2bVar.L1;
                boolean z = jpdVar == null || !e0.E0(jpdVar.set.id, true);
                jpd jpdVar2 = i2bVar.L1;
                if (jpdVar2 != null && (uzcVar = jpdVar2.set) != null && uzcVar.creator && i2bVar.r1 == null) {
                    i2bVar.q1.e(3, R.drawable.tabs_reorder, md6.M0(2131744234, null));
                    i2bVar.q1.e(4, R.drawable.msg_edit, md6.M0(2131751187, null));
                    if (z) {
                        i2bVar.r1 = i2bVar.q1.e(5, R.drawable.msg_delete, md6.M0(2131751521, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, i2bVar.K0, i2bVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, md6.M0(2131753710, null), false, i2bVar.K0).setOnClickListener(new w1b(i2bVar, b4));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, md6.M0(2131744244, null), false, i2bVar.K0);
                        int i = eve.k7;
                        i2bVar.P(i);
                        c.c(i, i);
                        c.i(0.1f, i);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, md6.M0(2131744237, null), false, i2bVar.K0).setOnClickListener(new w1b(i2bVar, (byte) 5));
                        c.setOnClickListener(new w1b(i2bVar, b2));
                        i2bVar.r1 = i2bVar.q1.i(R.drawable.msg_delete, null, md6.M0(2131751521, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    i2bVar.q1.a(-1);
                    n47 n47Var = new n47(i2bVar.a, 4, i2bVar.K0, i2bVar.getContext(), new ArrayList());
                    n47Var.setOnClickListener(new w1b(i2bVar, b3));
                    n47Var.setTag(R.id.fit_width_tag, 1);
                    t7 t7Var = i2bVar.q1;
                    t7Var.q();
                    t7Var.b.a(n47Var, new LinearLayout.LayoutParams(-1, -2));
                    int u0 = eve.u0(eve.k7, i2bVar.K0);
                    i2bVar.r1.d(u0, u0);
                    i2bVar.r1.setSelectorColor(eve.q1(0.1f, u0));
                    if (i2bVar.r1.getRightIcon() != null) {
                        i2bVar.r1.getRightIcon().setColorFilter(u0);
                    }
                }
                if (i2bVar.q1.getPopupLayout() != null) {
                    i2bVar.q1.getPopupLayout().requestLayout();
                }
                i2bVar.q1.V(null, null);
                break;
            case 2:
                i2bVar.E0();
                break;
            case 3:
                if (i2bVar.R1 != null) {
                    i2bVar.I0(i2bVar.N1);
                    i2bVar.E0();
                    i2bVar.N1 = null;
                    break;
                } else {
                    i2bVar.U1.r(i2bVar.M1, null, i2bVar.L1, null, i2bVar.b2, true, 0, 0);
                    i2bVar.dismiss();
                    break;
                }
            case 4:
                i2bVar.q1.getPopupLayout().getSwipeBack().b(true);
                break;
            case 5:
                i2bVar.q1.p();
                i2bVar.dismiss();
                ut6.e0(i2bVar.a).j2(i2bVar.getContext(), i2bVar.L1, 1, i2bVar.E1, true, true);
                break;
            case 6:
                i2bVar.q1.p();
                hbi.b(i2bVar.L1.set, i2bVar.K0, i2bVar.getContext(), new y1b(i2bVar, b4));
                break;
            case 7:
                i2bVar.q1.p();
                i2bVar.dismiss();
                pm.i3(new y1b(i2bVar, (byte) 3), 200L);
                break;
            case 8:
                e eVar = i2bVar.E1;
                if (eVar != null) {
                    new gn8(eVar, 11, false).show();
                    break;
                } else if (i2bVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) i2bVar.getContext()).u0(new PremiumPreviewFragment(0, null));
                    break;
                }
                break;
            case 9:
                xy xyVar = i2bVar.W1;
                gf5 gf5Var = (gf5) xyVar.d;
                h66 h66Var = gf5Var.h;
                boolean z2 = gf5Var.R;
                int K0 = h66Var.K0();
                k79 k79Var = (k79) gf5Var.d.N(K0);
                int top = k79Var != null ? k79Var.a.getTop() : Integer.MAX_VALUE;
                int i2 = gf5Var.n;
                if (xyVar.b) {
                    gf5Var.r = null;
                    gf5Var.s = true;
                } else {
                    gf5Var.r = (jpd) xyVar.c;
                    gf5Var.s = false;
                }
                if (z2) {
                    pm.i3(new c55(xyVar, (byte) 16), 350L);
                }
                gf5Var.u0();
                gf5Var.s0(gf5Var.r, true);
                if (i2 != -1) {
                    if (!gf5Var.Q) {
                        for (int i3 = 0; i3 < gf5Var.d.getChildCount(); i3++) {
                            View childAt = gf5Var.d.getChildAt(i3);
                            if (gf5Var.d.W(childAt).b() == gf5Var.I + i2) {
                                ((j1b) childAt).b(false, true);
                            }
                        }
                    }
                    gf5Var.e.g(i2);
                }
                if (gf5Var.n != -1) {
                    if (!gf5Var.Q) {
                        for (int i4 = 0; i4 < gf5Var.d.getChildCount(); i4++) {
                            View childAt2 = gf5Var.d.getChildAt(i4);
                            if (gf5Var.d.W(childAt2).b() == gf5Var.I + gf5Var.n) {
                                ((j1b) childAt2).b(true, true);
                            }
                        }
                    }
                    gf5Var.e.g(gf5Var.n);
                }
                if (top != Integer.MAX_VALUE && !z2) {
                    gf5Var.h.g1(K0 + 1, top);
                }
                if (gf5Var.Q) {
                    gf5Var.P.Q("", false);
                    sjaVar = ((e) gf5Var).simpleActionBar;
                    sjaVar.y(true);
                }
                i2bVar.dismiss();
                break;
            case 10:
                i2bVar.dismiss();
                g2b g2bVar = i2bVar.V1;
                if (g2bVar != null) {
                    g2bVar.u();
                }
                if (i2bVar.O1 != null) {
                    Runnable runnable = (Runnable) ut6.e0(i2bVar.a).X.f(i2bVar.O1.id);
                    if (runnable != null) {
                        runnable.run();
                        break;
                    } else {
                        bde bdeVar = new bde();
                        bdeVar.stickerset = i2bVar.O1;
                        ConnectionsManager.getInstance(i2bVar.a).sendRequest(bdeVar, new xfa(i2bVar, (byte) 5));
                        break;
                    }
                }
                break;
            case 11:
                if (i2bVar.K1) {
                    i2bVar.B0();
                    break;
                } else {
                    i2bVar.D0();
                    break;
                }
            case 12:
                i2bVar.dismiss();
                ut6.e0(i2bVar.a).j2(i2bVar.getContext(), i2bVar.L1, 1, i2bVar.E1, true, i2bVar.c2);
                break;
            case 13:
                i2bVar.dismiss();
                ut6.e0(i2bVar.a).j2(i2bVar.getContext(), i2bVar.L1, 0, i2bVar.E1, true, i2bVar.c2);
                break;
            default:
                i2b i2bVar2 = this.b;
                Context context = i2bVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = md6.M0(2131748881, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                alertDialog$Builder.j(md6.M0(2131747786, null), new d7a((byte) 7));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, f2i.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView k = s98.k(context, 1, 16.0f);
                fwe.X(k, eve.n5, i2bVar2.K0);
                k.setMaxLines(1);
                k.setLines(1);
                k.setText("t.me/addstickers/");
                k.setInputType(16385);
                k.setGravity(51);
                k.setSingleLine(true);
                k.setVisibility(4);
                k.setImeOptions(6);
                k.setPadding(0, pm.M(4.0f), 0, 0);
                frameLayout.addView(k, f2i.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                fwe.F(editTextBoldCursor, eve.o5, eve.p5, eve.k7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                fwe.X(editTextBoldCursor, eve.d5, i2bVar2.K0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                fwe.l(editTextBoldCursor, 30, eve.A6, i2bVar2.K0);
                editTextBoldCursor.setCursorSize(pm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, pm.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new n38(i2bVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, f2i.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new bf4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(md6.M0(2131752532, null), new af4(editTextBoldCursor, (byte) 5));
                textView.setText(pm.X2(md6.M0(2131748880, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(pm.M(23.0f), pm.M(12.0f), pm.M(23.0f), pm.M(6.0f));
                fwe.X(textView, eve.k5, i2bVar2.K0);
                linearLayout.addView(textView, f2i.o(-1, -2));
                bfVar.setOnShowListener(new cf4(editTextBoldCursor, (byte) 3));
                bfVar.show();
                editTextBoldCursor.requestFocus();
                bfVar.d(-1).setOnClickListener(new sh(i2bVar2, iArr, editTextBoldCursor, textView, k, alertDialog$Builder, (byte) 4));
                break;
        }
    }
}
