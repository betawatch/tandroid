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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w02 extends z12 {
    public boolean k2;
    public float l2;
    public float m2;
    public boolean n2;
    public final /* synthetic */ ChatActivityEnterView o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w02(ChatActivityEnterView chatActivityEnterView, Context context, h8c h8cVar) {
        super(chatActivityEnterView, context, h8cVar);
        this.o2 = chatActivityEnterView;
        this.k2 = true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, x04, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.o2;
        yx1 yx1Var = chatActivityEnterView.H3;
        View view = chatActivityEnterView.v6;
        if (view != null) {
            setWindowView(view);
        } else if (yx1Var == null || yx1Var.getParentLayout() == null || !((ActionBarLayout) yx1Var.getParentLayout()).b) {
            setWindowView(chatActivityEnterView.G3.getWindow().getDecorView());
        } else {
            setWindowView(yx1Var.getParentLayout().getWindow().getDecorView());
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
    @Override // t04, org.telegram.ui.Components.EditTextBoldCursor, x04, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        lu3 lu3Var;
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
        lu3 lu3Var2 = chatActivityEnterView2.B6;
        if (lu3Var2 == null || !lu3Var2.d) {
            ut3 ut3Var = chatActivityEnterView2.m1;
            if (ut3Var == null) {
                lu3Var = null;
                z = lu3Var == null && lu3Var.d && getLayout() != null;
                float totalPaddingLeft = getTotalPaddingLeft();
                float offsetY = getOffsetY() + getTotalPaddingTop();
                if (z) {
                    canvas2 = canvas;
                    i = -1;
                } else {
                    int width = getLayout().getWidth();
                    int height = getLayout().getHeight();
                    lu3Var.getClass();
                    canvas2 = canvas;
                    i = canvas2.saveLayer(totalPaddingLeft - cn.M(8.0f), offsetY - cn.M(40.0f), width + totalPaddingLeft + cn.M(8.0f), cn.M(40.0f) + height + offsetY, null);
                }
                super.onDraw(canvas);
                if (z) {
                    chatActivityEnterView = chatActivityEnterView2;
                } else {
                    int width2 = getLayout().getWidth();
                    int height2 = getLayout().getHeight();
                    LinearGradient linearGradient = lu3Var.r;
                    w02 w02Var = lu3Var.b;
                    int[] iArr = lu3Var.A;
                    LinearGradient linearGradient2 = lu3Var.s;
                    float f7 = lu3Var.B;
                    Paint paint = lu3Var.q;
                    LinearGradient linearGradient3 = lu3Var.t;
                    Paint paint2 = lu3Var.p;
                    bfb bfbVar = lu3Var.c;
                    int i5 = i;
                    if (lu3Var.I) {
                        i2 = width2;
                    } else {
                        lu3Var.I = true;
                        i2 = width2;
                        if (lu3Var.D) {
                            lu3Var.e = SystemClock.uptimeMillis();
                        }
                        Runnable runnable = lu3Var.H;
                        lu3Var.H = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    float uptimeMillis = (SystemClock.uptimeMillis() - lu3Var.e) / 1000.0f;
                    float d = lu3Var.d(uptimeMillis);
                    float d2 = lu3Var.d(uptimeMillis - lu3Var.F);
                    float f8 = -cn.M(8.0f);
                    float f9 = -cn.M(40.0f);
                    float M = cn.M(8.0f) + i2;
                    float M2 = cn.M(40.0f) + height2;
                    canvas2.save();
                    canvas2.translate(totalPaddingLeft, offsetY);
                    if (lu3Var.C) {
                        float d3 = lu3Var.d(uptimeMillis - 0.28f);
                        f3 = 1.0f;
                        f = M;
                        lu3Var.e(linearGradient3, d3, Math.max(d3 + 1.0f, lu3Var.d(uptimeMillis - 0.12f)));
                        f2 = M2;
                        float f10 = uptimeMillis - (lu3Var.a / 1000.0f);
                        paint.setAlpha(f10 <= 0.0f ? j38.d4 : (int) (Math.max(0.0f, 1.0f - (f10 / 0.18f)) * 255.0f));
                    } else {
                        f = M;
                        f2 = M2;
                        f3 = 1.0f;
                        lu3Var.e(linearGradient3, d2 - cn.M(48.0f), d2);
                    }
                    paint.setShader(linearGradient3);
                    chatActivityEnterView = chatActivityEnterView2;
                    float f11 = f;
                    float f12 = f2;
                    canvas.drawRect(f8, f9, f11, f12, paint);
                    if (lu3Var.C) {
                        float f13 = lu3Var.E;
                        lu3Var.e(linearGradient2, d - f13, f13 + d);
                    } else {
                        lu3Var.e(linearGradient2, d2 - f7, d2);
                    }
                    paint2.setShader(linearGradient2);
                    canvas.drawRect(f8, f9, f11, f12, paint2);
                    canvas.restore();
                    canvas.restoreToCount(i5);
                    w02Var.getLocationInWindow(iArr);
                    lu3Var.z = lu3Var.y - ((j19.B(w02Var) ? w02Var.getOffsetY() : 0.0f) + ((w02Var.getTotalPaddingTop() + iArr[1]) - w02Var.getScrollY()));
                    canvas.save();
                    canvas.translate(totalPaddingLeft, offsetY + lu3Var.z);
                    if (lu3Var.h != null) {
                        if (d - (lu3Var.C ? lu3Var.E : f7) < lu3Var.g) {
                            int saveLayer = canvas.saveLayer(f8, lu3Var.w - cn.M(2.0f), Math.max(f11, lu3Var.h.getWidth()), cn.M(2.0f) + lu3Var.w + lu3Var.x, null);
                            f4 = 0.0f;
                            canvas.drawBitmap(lu3Var.h, 0.0f, 0.0f, lu3Var.o);
                            if (lu3Var.C) {
                                float f14 = lu3Var.E;
                                lu3Var.e(linearGradient, d - f14, f14 + d);
                            } else {
                                lu3Var.e(linearGradient, d, d + f7);
                            }
                            paint2.setShader(linearGradient);
                            canvas.drawRect(f8, f9, Math.max(f11, lu3Var.h.getWidth()), Math.max(f12, cn.M(40.0f) + lu3Var.h.getHeight()), paint2);
                            canvas.restoreToCount(saveLayer);
                            float f15 = cn.p;
                            float max = Math.max(0.05f, (lu3Var.a - (SystemClock.uptimeMillis() - lu3Var.e)) / 1000.0f);
                            while (true) {
                                i3 = lu3Var.m;
                                if (i3 < lu3Var.k) {
                                    break;
                                }
                                float[] fArr = lu3Var.i;
                                int i6 = i3 * 3;
                                if (fArr[i6 + 2] > d) {
                                    break;
                                }
                                lu3Var.m = i3 + 1;
                                if (!lu3Var.C) {
                                    bfbVar.h(fArr[i6], fArr[i6 + 1], ((bfbVar.d() * 34.0f) + 10.0f) * f15, (-((bfbVar.d() * 20.0f) + 6.0f)) * f15, Math.min(max, (bfbVar.d() * 0.3f) + 0.26f), 0.0f);
                                } else if (bfbVar.d() >= 0.45f) {
                                    float[] fArr2 = lu3Var.i;
                                    bfbVar.h(fArr2[i6], fArr2[i6 + 1], ((bfbVar.d() * 60.0f) + 26.0f) * f15, (-((bfbVar.d() * 44.0f) + 10.0f)) * f15, Math.min(max, (bfbVar.d() * 0.14f) + 0.12f), 0.0f);
                                }
                            }
                            while (true) {
                                i4 = lu3Var.n;
                                if (i4 < lu3Var.l) {
                                    break;
                                }
                                float[] fArr3 = lu3Var.j;
                                int i7 = i4 * 3;
                                if (fArr3[i7 + 2] > d) {
                                    break;
                                }
                                float f16 = fArr3[i7];
                                int i8 = i7 + 1;
                                float f17 = fArr3[i8] - lu3Var.z;
                                lu3Var.n = i4 + 1;
                                float scrollY = w02Var.getScrollY();
                                if (lu3Var.j[i8] >= scrollY - cn.M(2.0f) && lu3Var.j[i8] <= scrollY + lu3Var.x + cn.M(2.0f)) {
                                    bfbVar.i((((bfbVar.d() * 16.0f) + 6.0f) * f15) + f16, ((bfbVar.d() - 0.5f) * 14.0f * f15) + f17, f16, f17, Math.min(max, (bfbVar.d() * 0.08f) + lu3Var.F + 0.04f));
                                }
                            }
                            bfbVar.b(canvas, f3);
                            canvas.restore();
                            f5 = uptimeMillis * 1000.0f;
                            f6 = lu3Var.a;
                            if (lu3Var.C) {
                                f4 = 180.0f;
                            }
                            if (f5 < f6 + f4) {
                                lu3Var.c();
                            } else {
                                w02Var.invalidate();
                            }
                        }
                    }
                    f4 = 0.0f;
                    float f152 = cn.p;
                    float max2 = Math.max(0.05f, (lu3Var.a - (SystemClock.uptimeMillis() - lu3Var.e)) / 1000.0f);
                    while (true) {
                        i3 = lu3Var.m;
                        if (i3 < lu3Var.k) {
                        }
                    }
                    while (true) {
                        i4 = lu3Var.n;
                        if (i4 < lu3Var.l) {
                        }
                    }
                    bfbVar.b(canvas, f3);
                    canvas.restore();
                    f5 = uptimeMillis * 1000.0f;
                    f6 = lu3Var.a;
                    if (lu3Var.C) {
                    }
                    if (f5 < f6 + f4) {
                    }
                }
                if (getLayout() == null && this.k2) {
                    this.k2 = false;
                    chatActivityEnterView.R(true);
                    return;
                }
            }
            lu3Var2 = ut3Var.a;
        }
        lu3Var = lu3Var2;
        if (lu3Var == null) {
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

    @Override // z12, t04, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (chatActivityEnterView.a0 != chatActivityEnterView.I0.getLineCount()) {
            boolean z = false;
            chatActivityEnterView.j2((chatActivityEnterView.I0.getLineCount() <= 2 || chatActivityEnterView.I0.getText() == null || TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) ? false : true);
            if (chatActivityEnterView.I0.getLineCount() > 2 && chatActivityEnterView.I0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) {
                z = true;
            }
            chatActivityEnterView.q2(z);
        }
    }

    @Override // z12, t04, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            float f = ChatActivityEnterView.s9;
            ChatActivityEnterView chatActivityEnterView = this.o2;
            if (chatActivityEnterView.I0 != null) {
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) chatActivityEnterView.getContext().getSystemService("clipboard");
                    ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() >= 1 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                        String htmlText = primaryClip.getItemAt(0).getHtmlText();
                        if (!TextUtils.isEmpty(htmlText)) {
                            HashMap hashMap = new HashMap();
                            ArrayList z = i0a.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (g1a.d(z, hashMap)) {
                                    pq7.v1(chatActivityEnterView.U);
                                    boolean z2 = g41.a;
                                    int max = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                    chatActivityEnterView.x1(chatActivityEnterView.I0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.I0.getText().subSequence(Math.max(max, min), chatActivityEnterView.I0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g1a.f(z, false));
                                u24.m(spannableStringBuilder, chatActivityEnterView.I0.getPaint().getFontMetricsInt(), false, null, 0);
                                co[] coVarArr = (co[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), co.class);
                                if (coVarArr != null) {
                                    for (co coVar : coVarArr) {
                                        coVar.applyFontMetrics(chatActivityEnterView.I0.getPaint().getFontMetricsInt(), rn.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                kj9[] kj9VarArr = (kj9[]) chatActivityEnterView.I0.getText().getSpans(max2, min2, kj9.class);
                                if (kj9VarArr == null || kj9VarArr.length <= 0) {
                                    lj9.c(spannableStringBuilder);
                                } else {
                                    kj9[] kj9VarArr2 = (kj9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), kj9.class);
                                    for (int i2 = 0; i2 < kj9VarArr2.length; i2++) {
                                        spannableStringBuilder.removeSpan(kj9VarArr2[i2]);
                                        spannableStringBuilder.removeSpan(kj9VarArr2[i2].a);
                                    }
                                }
                                w02 w02Var = chatActivityEnterView.I0;
                                w02Var.setText(w02Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.I0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.I0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // z12, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (!chatActivityEnterView.C()) {
            if (motionEvent.getAction() == 0 && chatActivityEnterView.R3 != null) {
                n9c.l(this, 36, l8c.gg, chatActivityEnterView.N4);
                chatActivityEnterView.R3.J0();
            }
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.l2 = motionEvent.getX();
            this.m2 = motionEvent.getY();
            this.n2 = true;
        } else if (this.n2 && motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getX() - this.l2) > cn.e || Math.abs(motionEvent.getY() - this.m2) > cn.e) {
                this.n2 = false;
            }
        } else if (this.n2) {
            if (chatActivityEnterView.R3 != null) {
                n9c.l(this, 36, l8c.gg, chatActivityEnterView.N4);
                chatActivityEnterView.R3.J0();
            }
            w02 w02Var = chatActivityEnterView.I0;
            if (w02Var != null && !cn.I3(w02Var)) {
                chatActivityEnterView.I0.clearFocus();
                chatActivityEnterView.I0.requestFocus();
            }
        }
        return this.n2;
    }

    @Override // z12, x04
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.o2.q2.invalidate();
    }
}
