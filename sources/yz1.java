// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yz1 extends b12 {
    public boolean k2;
    public float l2;
    public float m2;
    public boolean n2;
    public final /* synthetic */ ChatActivityEnterView o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz1(ChatActivityEnterView chatActivityEnterView, Context context, f6c f6cVar) {
        super(chatActivityEnterView, context, f6cVar);
        this.o2 = chatActivityEnterView;
        this.k2 = true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.o2;
        zw1 zw1Var = chatActivityEnterView.H3;
        View view = chatActivityEnterView.v6;
        if (view != null) {
            setWindowView(view);
        } else if (zw1Var == null || zw1Var.getParentLayout() == null || !((ActionBarLayout) zw1Var.getParentLayout()).b) {
            setWindowView(chatActivityEnterView.G3.getWindow().getDecorView());
        } else {
            setWindowView(zw1Var.getParentLayout().getWindow().getDecorView());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0375 A[EDGE_INSN: B:100:0x0375->B:84:0x0375 BREAK  A[LOOP:1: B:68:0x0300->B:80:0x0300], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02fe A[EDGE_INSN: B:101:0x02fe->B:67:0x02fe BREAK  A[LOOP:0: B:49:0x026c->B:58:0x026c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0394  */
    @Override // lz3, org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        et3 et3Var;
        boolean z;
        Canvas canvas2;
        int i;
        ChatActivityEnterView chatActivityEnterView;
        int i2;
        float f;
        float f2;
        float f3;
        float f4;
        int i3;
        int i4;
        float f5;
        float f6;
        ChatActivityEnterView chatActivityEnterView2 = this.o2;
        et3 et3Var2 = chatActivityEnterView2.B6;
        if (et3Var2 == null || !et3Var2.d) {
            ns3 ns3Var = chatActivityEnterView2.m1;
            if (ns3Var == null) {
                et3Var = null;
                z = et3Var == null && et3Var.d && getLayout() != null;
                float totalPaddingLeft = getTotalPaddingLeft();
                float offsetY = getOffsetY() + getTotalPaddingTop();
                if (z) {
                    canvas2 = canvas;
                    i = -1;
                } else {
                    int width = getLayout().getWidth();
                    int height = getLayout().getHeight();
                    et3Var.getClass();
                    canvas2 = canvas;
                    i = canvas2.saveLayer(totalPaddingLeft - cm.M(8.0f), offsetY - cm.M(40.0f), width + totalPaddingLeft + cm.M(8.0f), cm.M(40.0f) + height + offsetY, null);
                }
                super.onDraw(canvas);
                if (z) {
                    chatActivityEnterView = chatActivityEnterView2;
                } else {
                    int width2 = getLayout().getWidth();
                    int height2 = getLayout().getHeight();
                    LinearGradient linearGradient = et3Var.r;
                    yz1 yz1Var = et3Var.b;
                    int[] iArr = et3Var.A;
                    LinearGradient linearGradient2 = et3Var.s;
                    float f7 = et3Var.B;
                    Paint paint = et3Var.q;
                    LinearGradient linearGradient3 = et3Var.t;
                    Paint paint2 = et3Var.p;
                    edb edbVar = et3Var.c;
                    int i5 = i;
                    if (et3Var.I) {
                        i2 = width2;
                    } else {
                        et3Var.I = true;
                        i2 = width2;
                        if (et3Var.D) {
                            et3Var.e = SystemClock.uptimeMillis();
                        }
                        Runnable runnable = et3Var.H;
                        et3Var.H = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    float uptimeMillis = (SystemClock.uptimeMillis() - et3Var.e) / 1000.0f;
                    float d = et3Var.d(uptimeMillis);
                    float d2 = et3Var.d(uptimeMillis - et3Var.F);
                    float f8 = -cm.M(8.0f);
                    float f9 = -cm.M(40.0f);
                    float M = cm.M(8.0f) + i2;
                    float M2 = cm.M(40.0f) + height2;
                    canvas2.save();
                    canvas2.translate(totalPaddingLeft, offsetY);
                    if (et3Var.C) {
                        float d3 = et3Var.d(uptimeMillis - 0.28f);
                        f3 = 1.0f;
                        f = M;
                        et3Var.e(linearGradient3, d3, Math.max(d3 + 1.0f, et3Var.d(uptimeMillis - 0.12f)));
                        f2 = M2;
                        float f10 = uptimeMillis - (et3Var.a / 1000.0f);
                        paint.setAlpha(f10 <= 0.0f ? v18.d4 : (int) (Math.max(0.0f, 1.0f - (f10 / 0.18f)) * 255.0f));
                    } else {
                        f = M;
                        f2 = M2;
                        f3 = 1.0f;
                        et3Var.e(linearGradient3, d2 - cm.M(48.0f), d2);
                    }
                    paint.setShader(linearGradient3);
                    chatActivityEnterView = chatActivityEnterView2;
                    float f11 = f;
                    float f12 = f2;
                    canvas.drawRect(f8, f9, f11, f12, paint);
                    if (et3Var.C) {
                        float f13 = et3Var.E;
                        et3Var.e(linearGradient2, d - f13, f13 + d);
                    } else {
                        et3Var.e(linearGradient2, d2 - f7, d2);
                    }
                    paint2.setShader(linearGradient2);
                    canvas.drawRect(f8, f9, f11, f12, paint2);
                    canvas.restore();
                    canvas.restoreToCount(i5);
                    yz1Var.getLocationInWindow(iArr);
                    et3Var.z = et3Var.y - ((wz8.B(yz1Var) ? yz1Var.getOffsetY() : 0.0f) + ((yz1Var.getTotalPaddingTop() + iArr[1]) - yz1Var.getScrollY()));
                    canvas.save();
                    canvas.translate(totalPaddingLeft, offsetY + et3Var.z);
                    if (et3Var.h != null) {
                        if (d - (et3Var.C ? et3Var.E : f7) < et3Var.g) {
                            int saveLayer = canvas.saveLayer(f8, et3Var.w - cm.M(2.0f), Math.max(f11, et3Var.h.getWidth()), cm.M(2.0f) + et3Var.w + et3Var.x, null);
                            f4 = 0.0f;
                            canvas.drawBitmap(et3Var.h, 0.0f, 0.0f, et3Var.o);
                            if (et3Var.C) {
                                float f14 = et3Var.E;
                                et3Var.e(linearGradient, d - f14, f14 + d);
                            } else {
                                et3Var.e(linearGradient, d, d + f7);
                            }
                            paint2.setShader(linearGradient);
                            canvas.drawRect(f8, f9, Math.max(f11, et3Var.h.getWidth()), Math.max(f12, cm.M(40.0f) + et3Var.h.getHeight()), paint2);
                            canvas.restoreToCount(saveLayer);
                            float f15 = cm.p;
                            float max = Math.max(0.05f, (et3Var.a - (SystemClock.uptimeMillis() - et3Var.e)) / 1000.0f);
                            while (true) {
                                i3 = et3Var.m;
                                if (i3 < et3Var.k) {
                                    break;
                                }
                                float[] fArr = et3Var.i;
                                int i6 = i3 * 3;
                                if (fArr[i6 + 2] > d) {
                                    break;
                                }
                                et3Var.m = i3 + 1;
                                if (!et3Var.C) {
                                    edbVar.h(fArr[i6], fArr[i6 + 1], ((edbVar.d() * 34.0f) + 10.0f) * f15, (-((edbVar.d() * 20.0f) + 6.0f)) * f15, Math.min(max, (edbVar.d() * 0.3f) + 0.26f), 0.0f);
                                } else if (edbVar.d() >= 0.45f) {
                                    float[] fArr2 = et3Var.i;
                                    edbVar.h(fArr2[i6], fArr2[i6 + 1], ((edbVar.d() * 60.0f) + 26.0f) * f15, (-((edbVar.d() * 44.0f) + 10.0f)) * f15, Math.min(max, (edbVar.d() * 0.14f) + 0.12f), 0.0f);
                                }
                            }
                            while (true) {
                                i4 = et3Var.n;
                                if (i4 < et3Var.l) {
                                    break;
                                }
                                float[] fArr3 = et3Var.j;
                                int i7 = i4 * 3;
                                if (fArr3[i7 + 2] > d) {
                                    break;
                                }
                                float f16 = fArr3[i7];
                                int i8 = i7 + 1;
                                float f17 = fArr3[i8] - et3Var.z;
                                et3Var.n = i4 + 1;
                                float scrollY = yz1Var.getScrollY();
                                if (et3Var.j[i8] >= scrollY - cm.M(2.0f) && et3Var.j[i8] <= scrollY + et3Var.x + cm.M(2.0f)) {
                                    edbVar.i((((edbVar.d() * 16.0f) + 6.0f) * f15) + f16, ((edbVar.d() - 0.5f) * 14.0f * f15) + f17, f16, f17, Math.min(max, (edbVar.d() * 0.08f) + et3Var.F + 0.04f));
                                }
                            }
                            edbVar.b(canvas, f3);
                            canvas.restore();
                            f5 = uptimeMillis * 1000.0f;
                            f6 = et3Var.a;
                            if (et3Var.C) {
                                f4 = 180.0f;
                            }
                            if (f5 < f6 + f4) {
                                et3Var.c();
                            } else {
                                yz1Var.invalidate();
                            }
                        }
                    }
                    f4 = 0.0f;
                    float f152 = cm.p;
                    float max2 = Math.max(0.05f, (et3Var.a - (SystemClock.uptimeMillis() - et3Var.e)) / 1000.0f);
                    while (true) {
                        i3 = et3Var.m;
                        if (i3 < et3Var.k) {
                        }
                    }
                    while (true) {
                        i4 = et3Var.n;
                        if (i4 < et3Var.l) {
                        }
                    }
                    edbVar.b(canvas, f3);
                    canvas.restore();
                    f5 = uptimeMillis * 1000.0f;
                    f6 = et3Var.a;
                    if (et3Var.C) {
                    }
                    if (f5 < f6 + f4) {
                    }
                }
                if (getLayout() == null && this.k2) {
                    this.k2 = false;
                    chatActivityEnterView.P(true);
                    return;
                }
            }
            et3Var2 = ns3Var.a;
        }
        et3Var = et3Var2;
        if (et3Var == null) {
        }
        float totalPaddingLeft2 = getTotalPaddingLeft();
        float offsetY2 = getOffsetY() + getTotalPaddingTop();
        if (z) {
        }
        super.onDraw(canvas);
        if (z) {
        }
        if (getLayout() == null) {
        }
    }

    @Override // b12, lz3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (chatActivityEnterView.a0 != chatActivityEnterView.I0.getLineCount()) {
            boolean z = false;
            chatActivityEnterView.f2((chatActivityEnterView.I0.getLineCount() <= 2 || chatActivityEnterView.I0.getText() == null || TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) ? false : true);
            if (chatActivityEnterView.I0.getLineCount() > 2 && chatActivityEnterView.I0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) {
                z = true;
            }
            chatActivityEnterView.m2(z);
        }
    }

    @Override // b12, lz3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            float f = ChatActivityEnterView.j9;
            ChatActivityEnterView chatActivityEnterView = this.o2;
            if (chatActivityEnterView.I0 != null) {
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) chatActivityEnterView.getContext().getSystemService("clipboard");
                    ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() >= 1 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                        String htmlText = primaryClip.getItemAt(0).getHtmlText();
                        if (!TextUtils.isEmpty(htmlText)) {
                            HashMap hashMap = new HashMap();
                            ArrayList z = ry9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (pz9.d(z, hashMap)) {
                                    ep7.s1(chatActivityEnterView.U);
                                    boolean z2 = g31.a;
                                    int max = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                    chatActivityEnterView.t1(chatActivityEnterView.I0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.I0.getText().subSequence(Math.max(max, min), chatActivityEnterView.I0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pz9.f(z, false));
                                m14.m(spannableStringBuilder, chatActivityEnterView.I0.getPaint().getFontMetricsInt(), false, null, 0);
                                cn[] cnVarArr = (cn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cn.class);
                                if (cnVarArr != null) {
                                    for (cn cnVar : cnVarArr) {
                                        cnVar.applyFontMetrics(chatActivityEnterView.I0.getPaint().getFontMetricsInt(), rm.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                qh9[] qh9VarArr = (qh9[]) chatActivityEnterView.I0.getText().getSpans(max2, min2, qh9.class);
                                if (qh9VarArr == null || qh9VarArr.length <= 0) {
                                    rh9.c(spannableStringBuilder);
                                } else {
                                    qh9[] qh9VarArr2 = (qh9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qh9.class);
                                    for (int i2 = 0; i2 < qh9VarArr2.length; i2++) {
                                        spannableStringBuilder.removeSpan(qh9VarArr2[i2]);
                                        spannableStringBuilder.removeSpan(qh9VarArr2[i2].a);
                                    }
                                }
                                yz1 yz1Var = chatActivityEnterView.I0;
                                yz1Var.setText(yz1Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.I0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.I0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // b12, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (!chatActivityEnterView.A()) {
            if (motionEvent.getAction() == 0 && chatActivityEnterView.R3 != null) {
                m7c.l(this, 36, j6c.gg, chatActivityEnterView.N4);
                chatActivityEnterView.R3.J0();
            }
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.l2 = motionEvent.getX();
            this.m2 = motionEvent.getY();
            this.n2 = true;
        } else if (this.n2 && motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getX() - this.l2) > cm.e || Math.abs(motionEvent.getY() - this.m2) > cm.e) {
                this.n2 = false;
            }
        } else if (this.n2) {
            if (chatActivityEnterView.R3 != null) {
                m7c.l(this, 36, j6c.gg, chatActivityEnterView.N4);
                chatActivityEnterView.R3.J0();
            }
            yz1 yz1Var = chatActivityEnterView.I0;
            if (yz1Var != null && !cm.H3(yz1Var)) {
                chatActivityEnterView.I0.clearFocus();
                chatActivityEnterView.I0.requestFocus();
            }
        }
        return this.n2;
    }

    @Override // b12, pz3
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.o2.q2.invalidate();
    }
}
