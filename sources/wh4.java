// default package

import android.R;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi4 b;

    public /* synthetic */ wh4(fi4 fi4Var, byte b) {
        this.a = b;
        this.b = fi4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 6;
        fi4 fi4Var = this.b;
        byte b3 = 1;
        byte b4 = 0;
        switch (b) {
            case 0:
                String str = fi4Var.s;
                if (str != null) {
                    bm.g(str);
                    m41.b0(fi4Var.r).i(fi6.M0(2131748639, null)).j();
                    break;
                }
                break;
            case 1:
                fi4 fi4Var2 = this.b;
                FrameLayout frameLayout = fi4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                    fi4Var2.postDelayed(new ty3(fi4Var2, (byte) 24), 180L);
                }
                float[] fArr = fi4Var2.E;
                if (fi4Var2.y == null && fi4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(fi4Var2.getContext(), null);
                    c8 c8Var = new c8(fi4Var2.getContext(), true, false);
                    c8Var.k(fi6.M0(2131751223, null), org.telegram.messenger.beta.R.drawable.msg_edit, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, x2f.o(-1, 48));
                    c8Var.setOnClickListener(new wh4(fi4Var2, (byte) 4));
                    c8 c8Var2 = new c8(fi4Var2.getContext(), false, false);
                    c8Var2.k(fi6.M0(2131750423, null), org.telegram.messenger.beta.R.drawable.msg_qrcode, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, x2f.o(-1, 48));
                    c8Var2.setOnClickListener(new wh4(fi4Var2, (byte) 5));
                    c8 c8Var3 = new c8(fi4Var2.getContext(), false, true);
                    c8Var3.k(fi6.M0(2131751493, null), org.telegram.messenger.beta.R.drawable.msg_delete, null);
                    int i = vxb.j7;
                    c8Var3.c(i, i);
                    c8Var3.i(0.12f, i);
                    c8Var3.setOnClickListener(new wh4(fi4Var2, b2));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, x2f.o(-1, 48));
                    FrameLayout overlayContainerView = fi4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        zh4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        n91 n91Var = new n91(fi4Var2, fi4Var2.getContext(), overlayContainerView, (byte) 6);
                        jb jbVar = new jb(n91Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        overlayContainerView.addView(n91Var, x2f.c(-1.0f, -1));
                        float f2 = 0.0f;
                        n91Var.setAlpha(0.0f);
                        n91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        fi4Var2.y = o8Var;
                        o8Var.setOnDismissListener(new xh4(fi4Var2, n91Var, overlayContainerView, jbVar, (byte) 0));
                        fi4Var2.y.setOutsideTouchable(true);
                        fi4Var2.y.setFocusable(true);
                        fi4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        fi4Var2.y.setAnimationStyle(org.telegram.messenger.beta.R.style.PopupContextAnimation);
                        fi4Var2.y.setInputMethodMode(2);
                        fi4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ex3(fi4Var2, (byte) 19));
                        if (bm.R1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        fi4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - bm.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        break;
                    }
                }
                break;
            case 2:
                String str2 = fi4Var.s;
                if (str2 != null) {
                    bm.g(str2);
                    m41.b0(fi4Var.r).i(fi6.M0(2131748639, null)).j();
                    break;
                }
                break;
            case 3:
                if (fi4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", fi4Var.s);
                        fi4Var.r.startActivityForResult(Intent.createChooser(intent, fi6.M0(2131748831, null)), 500);
                        break;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                break;
            case 4:
                fi4 fi4Var3 = this.b;
                o8 o8Var2 = fi4Var3.y;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                hi4 hi4Var = fi4Var3.F.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = hi4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(fi4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(vxb.Q(fi4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fi4Var3.getContext());
                    int i2 = vxb.B5;
                    de deVar = alertDialog$Builder.a;
                    deVar.J = i2;
                    deVar.S = fi6.M0(2131750723, null);
                    alertDialog$Builder.g(fi6.M0(2131752564, null), new ai4(editTextBoldCursor, b4));
                    LinearLayout linearLayout = new LinearLayout(fi4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = vxb.d5;
                    xyb.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(hi4Var.c.b);
                    xyb.D(editTextBoldCursor, vxb.n5, null);
                    xyb.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(bm.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, x2f.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new bi4(alertDialog$Builder, b4));
                    editTextBoldCursor.addTextChangedListener(new ei4(editTextBoldCursor, b4));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(fi6.M0(2131745586, null), new ww2(fi4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    deVar.setOnShowListener(new ci4(editTextBoldCursor, b4));
                    deVar.setOnDismissListener(new di4(editTextBoldCursor, b4));
                    deVar.show();
                    deVar.p(vxb.v0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    break;
                }
                break;
            case 5:
                o8 o8Var3 = fi4Var.y;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                if (fi4Var.s != null) {
                    l79 l79Var = new l79(fi4Var.getContext(), fi6.M0(2131748891, null), fi4Var.s, fi6.M0(2131746148, null), false);
                    l79Var.y0();
                    l79Var.show();
                    break;
                }
                break;
            default:
                o8 o8Var4 = fi4Var.y;
                if (o8Var4 != null) {
                    o8Var4.d(true);
                }
                TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                hi4 hi4Var2 = fi4Var.F.c;
                tL_inputChatlistDialogFilter.filter_id = hi4Var2.c.a;
                tL_chatlists_deleteExportedInvite.slug = hi4Var2.f0();
                de deVar2 = new de(3, null, fi4Var.getContext());
                deVar2.r(180L);
                hi4Var2.getConnectionsManager().sendRequest(tL_chatlists_deleteExportedInvite, new lz3(fi4Var, deVar2, b3));
                break;
        }
    }
}
