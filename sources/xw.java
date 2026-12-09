// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ArticleViewer$WindowView;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xw implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ xw(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArticleViewer$WindowView articleViewer$WindowView;
        pub pubVar;
        byte b = this.a;
        byte b2 = 0;
        o oVar = this.b;
        switch (b) {
            case 0:
                if (oVar.L0 && (articleViewer$WindowView = oVar.g0) != null) {
                    oVar.L0 = false;
                    if (oVar.b != null) {
                        try {
                            articleViewer$WindowView.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        oVar.X(((dub) oVar.b.i).b);
                        oVar.b = null;
                        oVar.d = null;
                        View view = oVar.f;
                        if (view != null) {
                            view.invalidate();
                            break;
                        }
                    } else {
                        View view2 = oVar.f;
                        if (view2 != null && oVar.Q0.e0(view2)) {
                            if (oVar.f.getTag() == null || oVar.f.getTag() != "bottomSheet" || (pubVar = oVar.R0) == null) {
                                oVar.Q0.k0();
                            } else {
                                pubVar.k0();
                            }
                            if (oVar.Q0.w()) {
                                try {
                                    oVar.g0.performHapticFeedback(0, 2);
                                    break;
                                } catch (Exception unused2) {
                                    return;
                                }
                            }
                        } else if (oVar.d != null && oVar.f != null) {
                            try {
                                oVar.g0.performHapticFeedback(0, 2);
                            } catch (Exception unused3) {
                            }
                            int[] iArr = new int[2];
                            oVar.f.getLocationInWindow(iArr);
                            byte b3 = 1;
                            int M = (iArr[1] + oVar.e) - bm.M(54.0f);
                            if (M < 0) {
                                M = 0;
                            }
                            oVar.f.invalidate();
                            oVar.h = true;
                            View view3 = oVar.f;
                            o8 o8Var = oVar.I;
                            if (o8Var == null || !o8Var.isShowing()) {
                                if (oVar.C0 == null) {
                                    oVar.E0 = new Rect();
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(oVar.M, null);
                                    oVar.C0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
                                    oVar.C0.setBackgroundDrawable(oVar.M.getResources().getDrawable(R.drawable.menu_copy));
                                    oVar.C0.setAnimationEnabled(false);
                                    oVar.C0.setOnTouchListener(new c7(oVar, (byte) 1));
                                    oVar.C0.setDispatchKeyEventListener(new vt(oVar));
                                    oVar.C0.setShownFromBottom(false);
                                    TextView textView = new TextView(oVar.M);
                                    oVar.D0 = textView;
                                    int i = nwb.i6;
                                    pg0 f0 = nwb.f0(nwb.x0(null, i, false), 2, -1);
                                    hxb M2 = lxb.M(i);
                                    textView.setBackground(f0);
                                    lxb.j(textView, f0, null, M2, null);
                                    oVar.D0.setGravity(16);
                                    oVar.D0.setPadding(bm.M(20.0f), 0, bm.M(20.0f), 0);
                                    oVar.D0.setTextSize(1, 15.0f);
                                    oVar.D0.setTypeface(bm.o());
                                    oVar.D0.setText(kh6.M0(2131751725, null).toUpperCase());
                                    oVar.D0.setOnClickListener(new ut(oVar, (byte) 5));
                                    oVar.C0.addView(oVar.D0, k1f.c(48.0f, -2));
                                    o8 o8Var2 = new o8(oVar.C0, -2, -2);
                                    oVar.I = o8Var2;
                                    o8Var2.b = false;
                                    o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                                    oVar.I.setOutsideTouchable(true);
                                    oVar.I.setClippingEnabled(true);
                                    oVar.I.setInputMethodMode(2);
                                    oVar.I.setSoftInputMode(0);
                                    oVar.I.getContentView().setFocusableInTouchMode(true);
                                    oVar.I.setOnDismissListener(new z6(oVar, b3));
                                }
                                lxb.X(oVar.D0, nwb.E8, null);
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = oVar.C0;
                                if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
                                    lxb.h(nwb.G8, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                                }
                                oVar.C0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                                oVar.I.setFocusable(true);
                                oVar.I.showAtLocation(view3, 48, 0, M);
                                oVar.I.h();
                            } else {
                                oVar.I.d(true);
                            }
                            oVar.v0[0].b.setLayoutFrozen(true);
                            oVar.v0[0].b.setLayoutFrozen(false);
                            break;
                        }
                    }
                }
                break;
            default:
                xw xwVar = oVar.M0;
                if (xwVar == null) {
                    xwVar = new xw(oVar, b2);
                    oVar.M0 = xwVar;
                }
                ArticleViewer$WindowView articleViewer$WindowView2 = oVar.g0;
                if (articleViewer$WindowView2 != null) {
                    articleViewer$WindowView2.postDelayed(xwVar, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                    break;
                }
                break;
        }
    }
}
