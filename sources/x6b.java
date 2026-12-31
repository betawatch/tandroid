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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class x6b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l7b b;

    public /* synthetic */ x6b(l7b l7bVar, byte b) {
        this.a = b;
        this.b = l7bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rzc rzcVar;
        poa poaVar;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 7;
        byte b4 = 4;
        l7b l7bVar = this.b;
        switch (b) {
            case 0:
                l7bVar.dismiss();
                break;
            case 1:
                cw6 e0 = cw6.e0(l7bVar.a);
                dpd dpdVar = l7bVar.L1;
                boolean z = dpdVar == null || !e0.E0(dpdVar.set.id, true);
                dpd dpdVar2 = l7bVar.L1;
                if (dpdVar2 != null && (rzcVar = dpdVar2.set) != null && rzcVar.creator && l7bVar.r1 == null) {
                    l7bVar.q1.e(3, R.drawable.tabs_reorder, rf6.M0(2131744269, null));
                    l7bVar.q1.e(4, R.drawable.msg_edit, rf6.M0(2131751187, null));
                    if (z) {
                        l7bVar.r1 = l7bVar.q1.e(5, R.drawable.msg_delete, rf6.M0(2131751521, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, l7bVar.K0, l7bVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, rf6.M0(2131753710, null), false, l7bVar.K0).setOnClickListener(new x6b(l7bVar, b4));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, rf6.M0(2131744279, null), false, l7bVar.K0);
                        int i = ave.k7;
                        l7bVar.O(i);
                        c.c(i, i);
                        c.i(0.1f, i);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, rf6.M0(2131744272, null), false, l7bVar.K0).setOnClickListener(new x6b(l7bVar, (byte) 5));
                        c.setOnClickListener(new x6b(l7bVar, b2));
                        l7bVar.r1 = l7bVar.q1.i(R.drawable.msg_delete, null, rf6.M0(2131751521, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    l7bVar.q1.a(-1);
                    y67 y67Var = new y67(l7bVar.a, 4, l7bVar.K0, l7bVar.getContext(), new ArrayList());
                    y67Var.setOnClickListener(new x6b(l7bVar, b3));
                    y67Var.setTag(R.id.fit_width_tag, 1);
                    t7 t7Var = l7bVar.q1;
                    t7Var.q();
                    t7Var.b.a(y67Var, new LinearLayout.LayoutParams(-1, -2));
                    int u0 = ave.u0(ave.k7, l7bVar.K0);
                    l7bVar.r1.d(u0, u0);
                    l7bVar.r1.setSelectorColor(ave.q1(0.1f, u0));
                    if (l7bVar.r1.getRightIcon() != null) {
                        l7bVar.r1.getRightIcon().setColorFilter(u0);
                    }
                }
                if (l7bVar.q1.getPopupLayout() != null) {
                    l7bVar.q1.getPopupLayout().requestLayout();
                }
                l7bVar.q1.V(null, null);
                break;
            case 2:
                l7bVar.D0();
                break;
            case 3:
                if (l7bVar.R1 != null) {
                    l7bVar.I0(l7bVar.N1);
                    l7bVar.D0();
                    l7bVar.N1 = null;
                    break;
                } else {
                    l7bVar.U1.d(l7bVar.M1, null, l7bVar.L1, null, l7bVar.b2, true, 0, 0);
                    l7bVar.dismiss();
                    break;
                }
            case 4:
                l7bVar.q1.getPopupLayout().getSwipeBack().b(true);
                break;
            case 5:
                l7bVar.q1.p();
                l7bVar.dismiss();
                cw6.e0(l7bVar.a).j2(l7bVar.getContext(), l7bVar.L1, 1, l7bVar.E1, true, true);
                break;
            case 6:
                l7bVar.q1.p();
                n7b.b(l7bVar.L1.set, l7bVar.K0, l7bVar.getContext(), new z6b(l7bVar, b4));
                break;
            case 7:
                l7bVar.q1.p();
                l7bVar.dismiss();
                pm.i3(new z6b(l7bVar, (byte) 3), 200L);
                break;
            case 8:
                e eVar = l7bVar.E1;
                if (eVar != null) {
                    new gq8(eVar, 11, false).show();
                    break;
                } else if (l7bVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) l7bVar.getContext()).u0(new PremiumPreviewFragment(0, null));
                    break;
                }
                break;
            case 9:
                yy yyVar = l7bVar.W1;
                ch5 ch5Var = (ch5) yyVar.d;
                l86 l86Var = ch5Var.h;
                boolean z2 = ch5Var.R;
                int K0 = l86Var.K0();
                bb9 bb9Var = (bb9) ch5Var.d.N(K0);
                int top = bb9Var != null ? bb9Var.a.getTop() : Integer.MAX_VALUE;
                int i2 = ch5Var.n;
                if (yyVar.b) {
                    ch5Var.r = null;
                    ch5Var.s = true;
                } else {
                    ch5Var.r = (dpd) yyVar.c;
                    ch5Var.s = false;
                }
                if (z2) {
                    pm.i3(new u65(yyVar, (byte) 17), 350L);
                }
                ch5Var.t0();
                ch5Var.r0(ch5Var.r, true);
                if (i2 != -1) {
                    if (!ch5Var.Q) {
                        for (int i3 = 0; i3 < ch5Var.d.getChildCount(); i3++) {
                            View childAt = ch5Var.d.getChildAt(i3);
                            if (ch5Var.d.W(childAt).b() == ch5Var.I + i2) {
                                ((j6b) childAt).b(false, true);
                            }
                        }
                    }
                    ch5Var.e.g(i2);
                }
                if (ch5Var.n != -1) {
                    if (!ch5Var.Q) {
                        for (int i4 = 0; i4 < ch5Var.d.getChildCount(); i4++) {
                            View childAt2 = ch5Var.d.getChildAt(i4);
                            if (ch5Var.d.W(childAt2).b() == ch5Var.I + ch5Var.n) {
                                ((j6b) childAt2).b(true, true);
                            }
                        }
                    }
                    ch5Var.e.g(ch5Var.n);
                }
                if (top != Integer.MAX_VALUE && !z2) {
                    ch5Var.h.g1(K0 + 1, top);
                }
                if (ch5Var.Q) {
                    ch5Var.P.Q("", false);
                    poaVar = ((e) ch5Var).simpleActionBar;
                    poaVar.y(true);
                }
                l7bVar.dismiss();
                break;
            case 10:
                l7bVar.dismiss();
                j7b j7bVar = l7bVar.V1;
                if (j7bVar != null) {
                    j7bVar.l();
                }
                if (l7bVar.O1 != null) {
                    Runnable runnable = (Runnable) cw6.e0(l7bVar.a).X.f(l7bVar.O1.id);
                    if (runnable != null) {
                        runnable.run();
                        break;
                    } else {
                        vce vceVar = new vce();
                        vceVar.stickerset = l7bVar.O1;
                        ConnectionsManager.getInstance(l7bVar.a).sendRequest(vceVar, new oka(l7bVar, (byte) 5));
                        break;
                    }
                }
                break;
            case 11:
                if (l7bVar.K1) {
                    l7bVar.A0();
                    break;
                } else {
                    l7bVar.C0();
                    break;
                }
            case 12:
                l7bVar.dismiss();
                cw6.e0(l7bVar.a).j2(l7bVar.getContext(), l7bVar.L1, 1, l7bVar.E1, true, l7bVar.c2);
                break;
            case 13:
                l7bVar.dismiss();
                cw6.e0(l7bVar.a).j2(l7bVar.getContext(), l7bVar.L1, 0, l7bVar.E1, true, l7bVar.c2);
                break;
            default:
                l7b l7bVar2 = this.b;
                Context context = l7bVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = rf6.M0(2131748881, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                alertDialog$Builder.j(rf6.M0(2131747786, null), new qba((byte) 7));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, g2i.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView k = dd8.k(context, 1, 16.0f);
                bwe.X(k, ave.n5, l7bVar2.K0);
                k.setMaxLines(1);
                k.setLines(1);
                k.setText("t.me/addstickers/");
                k.setInputType(16385);
                k.setGravity(51);
                k.setSingleLine(true);
                k.setVisibility(4);
                k.setImeOptions(6);
                k.setPadding(0, pm.M(4.0f), 0, 0);
                frameLayout.addView(k, g2i.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                bwe.F(editTextBoldCursor, ave.o5, ave.p5, ave.k7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                bwe.X(editTextBoldCursor, ave.d5, l7bVar2.K0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                bwe.l(editTextBoldCursor, 30, ave.A6, l7bVar2.K0);
                editTextBoldCursor.setCursorSize(pm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, pm.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new d68(l7bVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, g2i.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new ug4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(rf6.M0(2131752532, null), new tg4(editTextBoldCursor, (byte) 5));
                textView.setText(pm.X2(rf6.M0(2131748880, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(pm.M(23.0f), pm.M(12.0f), pm.M(23.0f), pm.M(6.0f));
                bwe.X(textView, ave.k5, l7bVar2.K0);
                linearLayout.addView(textView, g2i.o(-1, -2));
                bfVar.setOnShowListener(new vg4(editTextBoldCursor, (byte) 3));
                bfVar.show();
                editTextBoldCursor.requestFocus();
                bfVar.d(-1).setOnClickListener(new qh(l7bVar2, iArr, editTextBoldCursor, textView, k, alertDialog$Builder, (byte) 4));
                break;
        }
    }
}
