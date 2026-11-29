// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z6b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p7b b;

    public /* synthetic */ z6b(p7b p7bVar, byte b) {
        this.a = b;
        this.b = p7bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TLRPC.StickerSet stickerSet;
        eoa eoaVar;
        byte b = this.a;
        byte b2 = 7;
        byte b3 = 6;
        byte b4 = 4;
        p7b p7bVar = this.b;
        switch (b) {
            case 0:
                p7bVar.dismiss();
                break;
            case 1:
                iu6 d0 = iu6.d0(p7bVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p7bVar.M1;
                boolean z = tL_messages_stickerSet == null || !d0.D0(tL_messages_stickerSet.set.id, true);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = p7bVar.M1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && p7bVar.s1 == null) {
                    p7bVar.r1.e(3, R.drawable.tabs_reorder, nd6.M0(2131744476, null));
                    p7bVar.r1.e(4, R.drawable.msg_edit, nd6.M0(2131751197, null));
                    if (z) {
                        p7bVar.s1 = p7bVar.r1.e(5, R.drawable.msg_delete, nd6.M0(2131751531, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, p7bVar.J0, p7bVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, nd6.M0(2131753717, null), false, p7bVar.J0).setOnClickListener(new z6b(p7bVar, b4));
                        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, nd6.M0(2131744486, null), false, p7bVar.J0);
                        int i = brb.q7;
                        p7bVar.T(i);
                        c.c(i, i);
                        c.h(0.1f, i);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, nd6.M0(2131744479, null), false, p7bVar.J0).setOnClickListener(new z6b(p7bVar, (byte) 5));
                        c.setOnClickListener(new z6b(p7bVar, b3));
                        p7bVar.s1 = p7bVar.r1.i(R.drawable.msg_delete, null, nd6.M0(2131751531, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    p7bVar.r1.a(-1);
                    o57 o57Var = new o57(p7bVar.a, 4, p7bVar.J0, p7bVar.getContext(), new ArrayList());
                    o57Var.setOnClickListener(new z6b(p7bVar, b2));
                    o57Var.setTag(R.id.fit_width_tag, 1);
                    r7 r7Var = p7bVar.r1;
                    r7Var.q();
                    r7Var.b.a(o57Var, new LinearLayout.LayoutParams(-1, -2));
                    int v0 = brb.v0(brb.q7, p7bVar.J0);
                    p7bVar.s1.d(v0, v0);
                    p7bVar.s1.setSelectorColor(brb.p1(0.1f, v0));
                    if (p7bVar.s1.getRightIcon() != null) {
                        p7bVar.s1.getRightIcon().setColorFilter(v0);
                    }
                }
                if (p7bVar.r1.getPopupLayout() != null) {
                    p7bVar.r1.getPopupLayout().requestLayout();
                }
                p7bVar.r1.U(null, null);
                break;
            case 2:
                p7bVar.J0();
                break;
            case 3:
                if (p7bVar.S1 != null) {
                    p7bVar.N0(p7bVar.O1);
                    p7bVar.J0();
                    p7bVar.O1 = null;
                    break;
                } else {
                    p7bVar.V1.e(p7bVar.N1, null, p7bVar.M1, null, p7bVar.c2, true, 0, 0);
                    p7bVar.dismiss();
                    break;
                }
            case 4:
                p7bVar.r1.getPopupLayout().getSwipeBack().b(true);
                break;
            case 5:
                p7bVar.r1.p();
                p7bVar.dismiss();
                iu6.d0(p7bVar.a).i2(p7bVar.getContext(), p7bVar.M1, 1, p7bVar.F1, true, true);
                break;
            case 6:
                p7bVar.r1.p();
                u7b.b(p7bVar.M1.set, p7bVar.J0, p7bVar.getContext(), new b7b(p7bVar, b4));
                break;
            case 7:
                p7bVar.r1.p();
                p7bVar.dismiss();
                hm.d3(new b7b(p7bVar, (byte) 3), 200L);
                break;
            case 8:
                e eVar = p7bVar.F1;
                if (eVar != null) {
                    new jn8(eVar, 11, false).show();
                    break;
                } else if (p7bVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) p7bVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    break;
                }
                break;
            case 9:
                bf5 bf5Var = p7bVar.X1;
                gf5 gf5Var = bf5Var.c;
                v66 v66Var = gf5Var.h;
                boolean z2 = gf5Var.O;
                int K0 = v66Var.K0();
                e99 e99Var = (e99) gf5Var.d.L(K0);
                int top = e99Var != null ? e99Var.a.getTop() : Integer.MAX_VALUE;
                int i2 = gf5Var.n;
                if (bf5Var.a) {
                    gf5Var.r = null;
                    gf5Var.s = true;
                } else {
                    gf5Var.r = bf5Var.b;
                    gf5Var.s = false;
                }
                if (z2) {
                    hm.d3(new na5(bf5Var, (byte) 9), 350L);
                }
                gf5Var.m0();
                gf5Var.k0(gf5Var.r, true);
                if (i2 != -1) {
                    if (!gf5Var.N) {
                        for (int i3 = 0; i3 < gf5Var.d.getChildCount(); i3++) {
                            View childAt = gf5Var.d.getChildAt(i3);
                            if (gf5Var.d.U(childAt).b() == gf5Var.F + i2) {
                                ((m6b) childAt).b(false, true);
                            }
                        }
                    }
                    gf5Var.e.g(i2);
                }
                if (gf5Var.n != -1) {
                    if (!gf5Var.N) {
                        for (int i4 = 0; i4 < gf5Var.d.getChildCount(); i4++) {
                            View childAt2 = gf5Var.d.getChildAt(i4);
                            if (gf5Var.d.U(childAt2).b() == gf5Var.F + gf5Var.n) {
                                ((m6b) childAt2).b(true, true);
                            }
                        }
                    }
                    gf5Var.e.g(gf5Var.n);
                }
                if (top != Integer.MAX_VALUE && !z2) {
                    gf5Var.h.g1(K0 + 1, top);
                }
                if (gf5Var.N) {
                    gf5Var.M.P("", false);
                    eoaVar = ((e) gf5Var).simpleActionBar;
                    eoaVar.p(true);
                }
                p7bVar.dismiss();
                break;
            case 10:
                p7bVar.dismiss();
                n7b n7bVar = p7bVar.W1;
                if (n7bVar != null) {
                    n7bVar.a();
                }
                if (p7bVar.P1 != null) {
                    Runnable runnable = (Runnable) iu6.d0(p7bVar.a).U.f(p7bVar.P1.id);
                    if (runnable != null) {
                        runnable.run();
                        break;
                    } else {
                        TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                        tL_messages_installStickerSet.stickerset = p7bVar.P1;
                        ConnectionsManager.getInstance(p7bVar.a).sendRequest(tL_messages_installStickerSet, new qs9(p7bVar, b2));
                        break;
                    }
                }
                break;
            case 11:
                if (p7bVar.L1) {
                    p7bVar.G0();
                    break;
                } else {
                    p7bVar.I0();
                    break;
                }
            case 12:
                p7bVar.dismiss();
                iu6.d0(p7bVar.a).i2(p7bVar.getContext(), p7bVar.M1, 1, p7bVar.F1, true, p7bVar.d2);
                break;
            case 13:
                p7bVar.dismiss();
                iu6.d0(p7bVar.a).i2(p7bVar.getContext(), p7bVar.M1, 0, p7bVar.F1, true, p7bVar.d2);
                break;
            default:
                p7b p7bVar2 = this.b;
                Context context = p7bVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = nd6.M0(2131748961, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                alertDialog$Builder.j(nd6.M0(2131747949, null), new ou9((byte) 22));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, dve.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                asb.X(textView2, brb.t5, p7bVar2.J0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, hm.L(4.0f), 0, 0);
                frameLayout.addView(textView2, dve.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                asb.F(editTextBoldCursor, brb.u5, brb.v5, brb.q7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                asb.X(editTextBoldCursor, brb.j5, p7bVar2.J0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                asb.l(editTextBoldCursor, 30, brb.G6, p7bVar2.J0);
                editTextBoldCursor.setCursorSize(hm.L(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, hm.L(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new m28(p7bVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, dve.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new hf4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(nd6.M0(2131752538, null), new gf4(editTextBoldCursor, (byte) 5));
                textView.setText(hm.S2(nd6.M0(2131748960, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(hm.L(23.0f), hm.L(12.0f), hm.L(23.0f), hm.L(6.0f));
                asb.X(textView, brb.q5, p7bVar2.J0);
                linearLayout.addView(textView, dve.o(-1, -2));
                ieVar.setOnShowListener(new if4(editTextBoldCursor, (byte) 3));
                ieVar.show();
                editTextBoldCursor.requestFocus();
                ieVar.c(-1).setOnClickListener(new xg(p7bVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                break;
        }
    }
}
