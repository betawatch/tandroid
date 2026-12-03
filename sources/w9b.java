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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w9b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mab b;

    public /* synthetic */ w9b(mab mabVar, byte b) {
        this.a = b;
        this.b = mabVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TLRPC.StickerSet stickerSet;
        ara araVar;
        byte b = this.a;
        byte b2 = 7;
        byte b3 = 6;
        byte b4 = 4;
        mab mabVar = this.b;
        switch (b) {
            case 0:
                mabVar.dismiss();
                break;
            case 1:
                gw6 d0 = gw6.d0(mabVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mabVar.I1;
                boolean z = tL_messages_stickerSet == null || !d0.D0(tL_messages_stickerSet.set.id, true);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mabVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && mabVar.o1 == null) {
                    mabVar.n1.e(3, R.drawable.tabs_reorder, of6.M0(2131744494, null));
                    mabVar.n1.e(4, R.drawable.msg_edit, of6.M0(2131751221, null));
                    if (z) {
                        mabVar.o1 = mabVar.n1.e(5, R.drawable.msg_delete, of6.M0(2131751555, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, mabVar.H0, mabVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, of6.M0(2131753741, null), false, mabVar.H0).setOnClickListener(new w9b(mabVar, b4));
                        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, of6.M0(2131744504, null), false, mabVar.H0);
                        int i = wtb.q7;
                        mabVar.Q(i);
                        c.c(i, i);
                        c.h(0.1f, i);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, of6.M0(2131744497, null), false, mabVar.H0).setOnClickListener(new w9b(mabVar, (byte) 5));
                        c.setOnClickListener(new w9b(mabVar, b3));
                        mabVar.o1 = mabVar.n1.i(R.drawable.msg_delete, null, of6.M0(2131751555, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    mabVar.n1.a(-1);
                    n77 n77Var = new n77(mabVar.a, 4, mabVar.H0, mabVar.getContext(), new ArrayList());
                    n77Var.setOnClickListener(new w9b(mabVar, b2));
                    n77Var.setTag(R.id.fit_width_tag, 1);
                    r7 r7Var = mabVar.n1;
                    r7Var.q();
                    r7Var.b.a(n77Var, new LinearLayout.LayoutParams(-1, -2));
                    int v0 = wtb.v0(wtb.q7, mabVar.H0);
                    mabVar.o1.d(v0, v0);
                    mabVar.o1.setSelectorColor(wtb.p1(0.1f, v0));
                    if (mabVar.o1.getRightIcon() != null) {
                        mabVar.o1.getRightIcon().setColorFilter(v0);
                    }
                }
                if (mabVar.n1.getPopupLayout() != null) {
                    mabVar.n1.getPopupLayout().requestLayout();
                }
                mabVar.n1.U(null, null);
                break;
            case 2:
                mabVar.D0();
                break;
            case 3:
                if (mabVar.O1 != null) {
                    mabVar.H0(mabVar.K1);
                    mabVar.D0();
                    mabVar.K1 = null;
                    break;
                } else {
                    mabVar.R1.e(mabVar.J1, null, mabVar.I1, null, mabVar.Y1, true, 0, 0);
                    mabVar.dismiss();
                    break;
                }
            case 4:
                mabVar.n1.getPopupLayout().getSwipeBack().b(true);
                break;
            case 5:
                mabVar.n1.p();
                mabVar.dismiss();
                gw6.d0(mabVar.a).i2(mabVar.getContext(), mabVar.I1, 1, mabVar.B1, true, true);
                break;
            case 6:
                mabVar.n1.p();
                rab.b(mabVar.I1.set, mabVar.H0, mabVar.getContext(), new y9b(mabVar, b4));
                break;
            case 7:
                mabVar.n1.p();
                mabVar.dismiss();
                ol.e3(new y9b(mabVar, (byte) 3), 200L);
                break;
            case 8:
                e eVar = mabVar.B1;
                if (eVar != null) {
                    new cq8(eVar, 11, false).show();
                    break;
                } else if (mabVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) mabVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    break;
                }
                break;
            case 9:
                bh5 bh5Var = mabVar.T1;
                gh5 gh5Var = bh5Var.c;
                u86 u86Var = gh5Var.h;
                boolean z2 = gh5Var.O;
                int K0 = u86Var.K0();
                vb9 vb9Var = (vb9) gh5Var.d.L(K0);
                int top = vb9Var != null ? vb9Var.a.getTop() : Integer.MAX_VALUE;
                int i2 = gh5Var.n;
                if (bh5Var.a) {
                    gh5Var.r = null;
                    gh5Var.s = true;
                } else {
                    gh5Var.r = bh5Var.b;
                    gh5Var.s = false;
                }
                if (z2) {
                    ol.e3(new qc5(bh5Var, (byte) 8), 350L);
                }
                gh5Var.m0();
                gh5Var.k0(gh5Var.r, true);
                if (i2 != -1) {
                    if (!gh5Var.N) {
                        for (int i3 = 0; i3 < gh5Var.d.getChildCount(); i3++) {
                            View childAt = gh5Var.d.getChildAt(i3);
                            if (gh5Var.d.U(childAt).b() == gh5Var.F + i2) {
                                ((j9b) childAt).b(false, true);
                            }
                        }
                    }
                    gh5Var.e.g(i2);
                }
                if (gh5Var.n != -1) {
                    if (!gh5Var.N) {
                        for (int i4 = 0; i4 < gh5Var.d.getChildCount(); i4++) {
                            View childAt2 = gh5Var.d.getChildAt(i4);
                            if (gh5Var.d.U(childAt2).b() == gh5Var.F + gh5Var.n) {
                                ((j9b) childAt2).b(true, true);
                            }
                        }
                    }
                    gh5Var.e.g(gh5Var.n);
                }
                if (top != Integer.MAX_VALUE && !z2) {
                    gh5Var.h.g1(K0 + 1, top);
                }
                if (gh5Var.N) {
                    gh5Var.M.P("", false);
                    araVar = ((e) gh5Var).simpleActionBar;
                    araVar.w(true);
                }
                mabVar.dismiss();
                break;
            case 10:
                mabVar.dismiss();
                kab kabVar = mabVar.S1;
                if (kabVar != null) {
                    kabVar.a();
                }
                if (mabVar.L1 != null) {
                    Runnable runnable = (Runnable) gw6.d0(mabVar.a).U.f(mabVar.L1.id);
                    if (runnable != null) {
                        runnable.run();
                        break;
                    } else {
                        TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                        tL_messages_installStickerSet.stickerset = mabVar.L1;
                        ConnectionsManager.getInstance(mabVar.a).sendRequest(tL_messages_installStickerSet, new hv9(mabVar, b2));
                        break;
                    }
                }
                break;
            case 11:
                if (mabVar.H1) {
                    mabVar.A0();
                    break;
                } else {
                    mabVar.C0();
                    break;
                }
            case 12:
                mabVar.dismiss();
                gw6.d0(mabVar.a).i2(mabVar.getContext(), mabVar.I1, 1, mabVar.B1, true, mabVar.Z1);
                break;
            case 13:
                mabVar.dismiss();
                gw6.d0(mabVar.a).i2(mabVar.getContext(), mabVar.I1, 0, mabVar.B1, true, mabVar.Z1);
                break;
            default:
                mab mabVar2 = this.b;
                Context context = mabVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = of6.M0(2131748985, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                alertDialog$Builder.j(of6.M0(2131747968, null), new cx9((byte) 26));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, sye.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                uub.X(textView2, wtb.t5, mabVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, ol.M(4.0f), 0, 0);
                frameLayout.addView(textView2, sye.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                uub.F(editTextBoldCursor, wtb.u5, wtb.v5, wtb.q7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                uub.X(editTextBoldCursor, wtb.j5, mabVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                uub.l(editTextBoldCursor, 30, wtb.G6, mabVar2.H0);
                editTextBoldCursor.setCursorSize(ol.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, ol.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new c58(mabVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, sye.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new wg4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(of6.M0(2131752562, null), new vg4(editTextBoldCursor, (byte) 5));
                textView.setText(ol.T2(of6.M0(2131748984, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(ol.M(23.0f), ol.M(12.0f), ol.M(23.0f), ol.M(6.0f));
                uub.X(textView, wtb.q5, mabVar2.H0);
                linearLayout.addView(textView, sye.o(-1, -2));
                pdVar.setOnShowListener(new xg4(editTextBoldCursor, (byte) 3));
                pdVar.show();
                editTextBoldCursor.requestFocus();
                pdVar.c(-1).setOnClickListener(new eg(mabVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                break;
        }
    }
}
