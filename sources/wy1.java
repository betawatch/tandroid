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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wy1 extends zz1 {
    public boolean h2;
    public float i2;
    public float j2;
    public boolean k2;
    public final /* synthetic */ ChatActivityEnterView l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy1(ChatActivityEnterView chatActivityEnterView, Context context, stb stbVar) {
        super(chatActivityEnterView, context, stbVar);
        this.l2 = chatActivityEnterView;
        this.h2 = true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, ew3, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.l2;
        cw1 cw1Var = chatActivityEnterView.E3;
        View view = chatActivityEnterView.u6;
        if (view != null) {
            setWindowView(view);
        } else if (cw1Var == null || cw1Var.getParentLayout() == null || !((ActionBarLayout) cw1Var.getParentLayout()).b) {
            setWindowView(chatActivityEnterView.D3.getWindow().getDecorView());
        } else {
            setWindowView(cw1Var.getParentLayout().getWindow().getDecorView());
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
    @Override // aw3, org.telegram.ui.Components.EditTextBoldCursor, ew3, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        tp3 tp3Var;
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
        ChatActivityEnterView chatActivityEnterView2 = this.l2;
        tp3 tp3Var2 = chatActivityEnterView2.A6;
        if (tp3Var2 == null || !tp3Var2.d) {
            dp3 dp3Var = chatActivityEnterView2.j1;
            if (dp3Var == null) {
                tp3Var = null;
                z = tp3Var == null && tp3Var.d && getLayout() != null;
                float totalPaddingLeft = getTotalPaddingLeft();
                float offsetY = getOffsetY() + getTotalPaddingTop();
                if (z) {
                    canvas2 = canvas;
                    i = -1;
                } else {
                    int width = getLayout().getWidth();
                    int height = getLayout().getHeight();
                    tp3Var.getClass();
                    canvas2 = canvas;
                    i = canvas2.saveLayer(totalPaddingLeft - pl.M(8.0f), offsetY - pl.M(40.0f), width + totalPaddingLeft + pl.M(8.0f), pl.M(40.0f) + height + offsetY, null);
                }
                super.onDraw(canvas);
                if (z) {
                    chatActivityEnterView = chatActivityEnterView2;
                } else {
                    int width2 = getLayout().getWidth();
                    int height2 = getLayout().getHeight();
                    LinearGradient linearGradient = tp3Var.r;
                    wy1 wy1Var = tp3Var.b;
                    int[] iArr = tp3Var.A;
                    LinearGradient linearGradient2 = tp3Var.s;
                    float f7 = tp3Var.B;
                    Paint paint = tp3Var.q;
                    LinearGradient linearGradient3 = tp3Var.t;
                    Paint paint2 = tp3Var.p;
                    f1b f1bVar = tp3Var.c;
                    int i5 = i;
                    if (tp3Var.I) {
                        i2 = width2;
                    } else {
                        tp3Var.I = true;
                        i2 = width2;
                        if (tp3Var.D) {
                            tp3Var.e = SystemClock.uptimeMillis();
                        }
                        Runnable runnable = tp3Var.H;
                        tp3Var.H = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    float uptimeMillis = (SystemClock.uptimeMillis() - tp3Var.e) / 1000.0f;
                    float d = tp3Var.d(uptimeMillis);
                    float d2 = tp3Var.d(uptimeMillis - tp3Var.F);
                    float f8 = -pl.M(8.0f);
                    float f9 = -pl.M(40.0f);
                    float M = pl.M(8.0f) + i2;
                    float M2 = pl.M(40.0f) + height2;
                    canvas2.save();
                    canvas2.translate(totalPaddingLeft, offsetY);
                    if (tp3Var.C) {
                        float d3 = tp3Var.d(uptimeMillis - 0.28f);
                        f3 = 1.0f;
                        f = M;
                        tp3Var.e(linearGradient3, d3, Math.max(d3 + 1.0f, tp3Var.d(uptimeMillis - 0.12f)));
                        f2 = M2;
                        float f10 = uptimeMillis - (tp3Var.a / 1000.0f);
                        paint.setAlpha(f10 <= 0.0f ? es7.d4 : (int) (Math.max(0.0f, 1.0f - (f10 / 0.18f)) * 255.0f));
                    } else {
                        f = M;
                        f2 = M2;
                        f3 = 1.0f;
                        tp3Var.e(linearGradient3, d2 - pl.M(48.0f), d2);
                    }
                    paint.setShader(linearGradient3);
                    chatActivityEnterView = chatActivityEnterView2;
                    float f11 = f;
                    float f12 = f2;
                    canvas.drawRect(f8, f9, f11, f12, paint);
                    if (tp3Var.C) {
                        float f13 = tp3Var.E;
                        tp3Var.e(linearGradient2, d - f13, f13 + d);
                    } else {
                        tp3Var.e(linearGradient2, d2 - f7, d2);
                    }
                    paint2.setShader(linearGradient2);
                    canvas.drawRect(f8, f9, f11, f12, paint2);
                    canvas.restore();
                    canvas.restoreToCount(i5);
                    wy1Var.getLocationInWindow(iArr);
                    tp3Var.z = tp3Var.y - ((op8.A(wy1Var) ? wy1Var.getOffsetY() : 0.0f) + ((wy1Var.getTotalPaddingTop() + iArr[1]) - wy1Var.getScrollY()));
                    canvas.save();
                    canvas.translate(totalPaddingLeft, offsetY + tp3Var.z);
                    if (tp3Var.h != null) {
                        if (d - (tp3Var.C ? tp3Var.E : f7) < tp3Var.g) {
                            int saveLayer = canvas.saveLayer(f8, tp3Var.w - pl.M(2.0f), Math.max(f11, tp3Var.h.getWidth()), pl.M(2.0f) + tp3Var.w + tp3Var.x, null);
                            f4 = 0.0f;
                            canvas.drawBitmap(tp3Var.h, 0.0f, 0.0f, tp3Var.o);
                            if (tp3Var.C) {
                                float f14 = tp3Var.E;
                                tp3Var.e(linearGradient, d - f14, f14 + d);
                            } else {
                                tp3Var.e(linearGradient, d, d + f7);
                            }
                            paint2.setShader(linearGradient);
                            canvas.drawRect(f8, f9, Math.max(f11, tp3Var.h.getWidth()), Math.max(f12, pl.M(40.0f) + tp3Var.h.getHeight()), paint2);
                            canvas.restoreToCount(saveLayer);
                            float f15 = pl.p;
                            float max = Math.max(0.05f, (tp3Var.a - (SystemClock.uptimeMillis() - tp3Var.e)) / 1000.0f);
                            while (true) {
                                i3 = tp3Var.m;
                                if (i3 < tp3Var.k) {
                                    break;
                                }
                                float[] fArr = tp3Var.i;
                                int i6 = i3 * 3;
                                if (fArr[i6 + 2] > d) {
                                    break;
                                }
                                tp3Var.m = i3 + 1;
                                if (!tp3Var.C) {
                                    f1bVar.h(fArr[i6], fArr[i6 + 1], ((f1bVar.d() * 34.0f) + 10.0f) * f15, (-((f1bVar.d() * 20.0f) + 6.0f)) * f15, Math.min(max, (f1bVar.d() * 0.3f) + 0.26f), 0.0f);
                                } else if (f1bVar.d() >= 0.45f) {
                                    float[] fArr2 = tp3Var.i;
                                    f1bVar.h(fArr2[i6], fArr2[i6 + 1], ((f1bVar.d() * 60.0f) + 26.0f) * f15, (-((f1bVar.d() * 44.0f) + 10.0f)) * f15, Math.min(max, (f1bVar.d() * 0.14f) + 0.12f), 0.0f);
                                }
                            }
                            while (true) {
                                i4 = tp3Var.n;
                                if (i4 < tp3Var.l) {
                                    break;
                                }
                                float[] fArr3 = tp3Var.j;
                                int i7 = i4 * 3;
                                if (fArr3[i7 + 2] > d) {
                                    break;
                                }
                                float f16 = fArr3[i7];
                                int i8 = i7 + 1;
                                float f17 = fArr3[i8] - tp3Var.z;
                                tp3Var.n = i4 + 1;
                                float scrollY = wy1Var.getScrollY();
                                if (tp3Var.j[i8] >= scrollY - pl.M(2.0f) && tp3Var.j[i8] <= scrollY + tp3Var.x + pl.M(2.0f)) {
                                    f1bVar.i((((f1bVar.d() * 16.0f) + 6.0f) * f15) + f16, ((f1bVar.d() - 0.5f) * 14.0f * f15) + f17, f16, f17, Math.min(max, (f1bVar.d() * 0.08f) + tp3Var.F + 0.04f));
                                }
                            }
                            f1bVar.b(canvas, f3);
                            canvas.restore();
                            f5 = uptimeMillis * 1000.0f;
                            f6 = tp3Var.a;
                            if (tp3Var.C) {
                                f4 = 180.0f;
                            }
                            if (f5 < f6 + f4) {
                                tp3Var.c();
                            } else {
                                wy1Var.invalidate();
                            }
                        }
                    }
                    f4 = 0.0f;
                    float f152 = pl.p;
                    float max2 = Math.max(0.05f, (tp3Var.a - (SystemClock.uptimeMillis() - tp3Var.e)) / 1000.0f);
                    while (true) {
                        i3 = tp3Var.m;
                        if (i3 < tp3Var.k) {
                        }
                    }
                    while (true) {
                        i4 = tp3Var.n;
                        if (i4 < tp3Var.l) {
                        }
                    }
                    f1bVar.b(canvas, f3);
                    canvas.restore();
                    f5 = uptimeMillis * 1000.0f;
                    f6 = tp3Var.a;
                    if (tp3Var.C) {
                    }
                    if (f5 < f6 + f4) {
                    }
                }
                if (getLayout() == null && this.h2) {
                    this.h2 = false;
                    chatActivityEnterView.Q(true);
                    return;
                }
            }
            tp3Var2 = dp3Var.a;
        }
        tp3Var = tp3Var2;
        if (tp3Var == null) {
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

    @Override // zz1, aw3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.l2;
        if (chatActivityEnterView.U != chatActivityEnterView.F0.getLineCount()) {
            boolean z = false;
            chatActivityEnterView.c2((chatActivityEnterView.F0.getLineCount() <= 2 || chatActivityEnterView.F0.getText() == null || TextUtils.isEmpty(chatActivityEnterView.F0.getText().toString().trim())) ? false : true);
            if (chatActivityEnterView.F0.getLineCount() > 2 && chatActivityEnterView.F0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.F0.getText().toString().trim())) {
                z = true;
            }
            chatActivityEnterView.j2(z);
        }
    }

    @Override // zz1, aw3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            int i2 = ChatActivityEnterView.Y7;
            ChatActivityEnterView chatActivityEnterView = this.l2;
            if (chatActivityEnterView.F0 != null) {
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) chatActivityEnterView.getContext().getSystemService("clipboard");
                    ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() >= 1 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                        String htmlText = primaryClip.getItemAt(0).getHtmlText();
                        if (!TextUtils.isEmpty(htmlText)) {
                            HashMap hashMap = new HashMap();
                            ArrayList z = eo9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (dp9.d(z, hashMap)) {
                                    ah7.s1(chatActivityEnterView.R);
                                    boolean z2 = e21.a;
                                    int max = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                    chatActivityEnterView.q1(chatActivityEnterView.F0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.F0.getText().subSequence(Math.max(max, min), chatActivityEnterView.F0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dp9.f(z, false));
                                tx3.m(spannableStringBuilder, chatActivityEnterView.F0.getPaint().getFontMetricsInt(), false, null, 0);
                                pm[] pmVarArr = (pm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pm.class);
                                if (pmVarArr != null) {
                                    for (pm pmVar : pmVarArr) {
                                        pmVar.applyFontMetrics(chatActivityEnterView.F0.getPaint().getFontMetricsInt(), em.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                a79[] a79VarArr = (a79[]) chatActivityEnterView.F0.getText().getSpans(max2, min2, a79.class);
                                if (a79VarArr == null || a79VarArr.length <= 0) {
                                    b79.c(spannableStringBuilder);
                                } else {
                                    a79[] a79VarArr2 = (a79[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a79.class);
                                    for (int i3 = 0; i3 < a79VarArr2.length; i3++) {
                                        spannableStringBuilder.removeSpan(a79VarArr2[i3]);
                                        spannableStringBuilder.removeSpan(a79VarArr2[i3].a);
                                    }
                                }
                                wy1 wy1Var = chatActivityEnterView.F0;
                                wy1Var.setText(wy1Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.F0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.F0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // zz1, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.l2;
        if (!chatActivityEnterView.z()) {
            if (motionEvent.getAction() == 0 && chatActivityEnterView.O3 != null) {
                uub.l(this, 36, wtb.mg, chatActivityEnterView.K4);
                chatActivityEnterView.O3.W0();
            }
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.i2 = motionEvent.getX();
            this.j2 = motionEvent.getY();
            this.k2 = true;
        } else if (this.k2 && motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getX() - this.i2) > pl.e || Math.abs(motionEvent.getY() - this.j2) > pl.e) {
                this.k2 = false;
            }
        } else if (this.k2) {
            if (chatActivityEnterView.O3 != null) {
                uub.l(this, 36, wtb.mg, chatActivityEnterView.K4);
                chatActivityEnterView.O3.W0();
            }
            wy1 wy1Var = chatActivityEnterView.F0;
            if (wy1Var != null && !pl.G3(wy1Var)) {
                chatActivityEnterView.F0.clearFocus();
                chatActivityEnterView.F0.requestFocus();
            }
        }
        return this.k2;
    }

    @Override // zz1, ew3
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.l2.n2.invalidate();
    }
}
