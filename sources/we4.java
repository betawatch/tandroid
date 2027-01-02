// default package

import android.R;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class we4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff4 b;

    public /* synthetic */ we4(ff4 ff4Var, byte b) {
        this.a = b;
        this.b = ff4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 6;
        ff4 ff4Var = this.b;
        byte b4 = 0;
        switch (b) {
            case 0:
                String str = ff4Var.s;
                if (str != null) {
                    pm.g(str);
                    d41.b0(ff4Var.r).i(md6.M0(2131748557, null)).j();
                    break;
                }
                break;
            case 1:
                ff4 ff4Var2 = this.b;
                FrameLayout frameLayout = ff4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                    ff4Var2.postDelayed(new mw3((Object) ff4Var2, (byte) 26), 180L);
                }
                float[] fArr = ff4Var2.H;
                if (ff4Var2.y == null && ff4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ff4Var2.getContext(), null);
                    c8 c8Var = new c8(ff4Var2.getContext(), true, false);
                    c8Var.k(md6.M0(2131751187, null), org.telegram.messenger.beta.R.drawable.msg_edit, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, f2i.o(-1, 48));
                    c8Var.setOnClickListener(new we4(ff4Var2, (byte) 4));
                    c8 c8Var2 = new c8(ff4Var2.getContext(), false, false);
                    c8Var2.k(md6.M0(2131750352, null), org.telegram.messenger.beta.R.drawable.msg_qrcode, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, f2i.o(-1, 48));
                    c8Var2.setOnClickListener(new we4(ff4Var2, (byte) 5));
                    c8 c8Var3 = new c8(ff4Var2.getContext(), false, true);
                    c8Var3.k(md6.M0(2131751457, null), org.telegram.messenger.beta.R.drawable.msg_delete, null);
                    int i = eve.j7;
                    c8Var3.c(i, i);
                    c8Var3.i(0.12f, i);
                    c8Var3.setOnClickListener(new we4(ff4Var2, b3));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, f2i.o(-1, 48));
                    FrameLayout overlayContainerView = ff4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        ff4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        c91 c91Var = new c91(ff4Var2, ff4Var2.getContext(), overlayContainerView, (byte) 6);
                        jb jbVar = new jb(c91Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        overlayContainerView.addView(c91Var, f2i.c(-1.0f, -1));
                        float f2 = 0.0f;
                        c91Var.setAlpha(0.0f);
                        c91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        ff4Var2.y = o8Var;
                        o8Var.setOnDismissListener(new ye4(ff4Var2, c91Var, overlayContainerView, jbVar, (byte) 0));
                        ff4Var2.y.setOutsideTouchable(true);
                        ff4Var2.y.setFocusable(true);
                        ff4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        ff4Var2.y.setAnimationStyle(org.telegram.messenger.beta.R.style.PopupContextAnimation);
                        ff4Var2.y.setInputMethodMode(2);
                        ff4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ur3(ff4Var2, (byte) 22));
                        if (pm.S1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        ff4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - pm.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        break;
                    }
                }
                break;
            case 2:
                String str2 = ff4Var.s;
                if (str2 != null) {
                    pm.g(str2);
                    d41.b0(ff4Var.r).i(md6.M0(2131748557, null)).j();
                    break;
                }
                break;
            case 3:
                if (ff4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", ff4Var.s);
                        ff4Var.r.startActivityForResult(Intent.createChooser(intent, md6.M0(2131748752, null)), 500);
                        break;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        return;
                    }
                }
                break;
            case 4:
                ff4 ff4Var3 = this.b;
                o8 o8Var2 = ff4Var3.y;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                gf4 gf4Var = (gf4) ff4Var3.I.d;
                hvb hvbVar = gf4Var.d;
                if (hvbVar != null && hvbVar.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(ff4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(eve.R(ff4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ff4Var3.getContext());
                    int i2 = eve.B5;
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.M = i2;
                    bfVar.V = md6.M0(2131750687, null);
                    alertDialog$Builder.g(md6.M0(2131752532, null), new af4(editTextBoldCursor, b4));
                    LinearLayout linearLayout = new LinearLayout(ff4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = eve.d5;
                    fwe.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(gf4Var.c.b);
                    fwe.D(editTextBoldCursor, eve.n5, null);
                    fwe.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(pm.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, pm.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, f2i.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new bf4(alertDialog$Builder, b4));
                    editTextBoldCursor.addTextChangedListener(new ef4(editTextBoldCursor, b4));
                    if (!TextUtils.isEmpty(hvbVar.title)) {
                        editTextBoldCursor.setText(hvbVar.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(md6.M0(2131745475, null), new st2(ff4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    bfVar.setOnShowListener(new cf4(editTextBoldCursor, b4));
                    bfVar.setOnDismissListener(new df4(editTextBoldCursor, b4));
                    bfVar.show();
                    bfVar.p(eve.v0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    break;
                }
                break;
            case 5:
                o8 o8Var3 = ff4Var.y;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                if (ff4Var.s != null) {
                    a09 a09Var = new a09(ff4Var.getContext(), md6.M0(2131748812, null), ff4Var.s, md6.M0(2131746037, null), false);
                    a09Var.z0();
                    a09Var.show();
                    break;
                }
                break;
            default:
                o8 o8Var4 = ff4Var.y;
                if (o8Var4 != null) {
                    o8Var4.d(true);
                }
                i4e i4eVar = new i4e();
                vyb vybVar = new vyb();
                i4eVar.chatlist = vybVar;
                gf4 gf4Var2 = (gf4) ff4Var.I.d;
                vybVar.filter_id = gf4Var2.c.a;
                i4eVar.slug = gf4Var2.k0();
                bf bfVar2 = new bf(3, null, ff4Var.getContext());
                bfVar2.r(180L);
                gf4Var2.getConnectionsManager().sendRequest(i4eVar, new fx3(ff4Var, bfVar2, b2));
                break;
        }
    }
}
