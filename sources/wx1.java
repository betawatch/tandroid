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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wx1 extends zy1 {
    public boolean h2;
    public float i2;
    public float j2;
    public boolean k2;
    public final /* synthetic */ ChatActivityEnterView l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx1(ChatActivityEnterView chatActivityEnterView, Context context, trb trbVar) {
        super(chatActivityEnterView, context, trbVar);
        this.l2 = chatActivityEnterView;
        this.h2 = true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pu3, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.l2;
        cv1 cv1Var = chatActivityEnterView.E3;
        View view = chatActivityEnterView.t6;
        if (view != null) {
            setWindowView(view);
        } else if (cv1Var == null || cv1Var.getParentLayout() == null || !((ActionBarLayout) cv1Var.getParentLayout()).b) {
            setWindowView(chatActivityEnterView.D3.getWindow().getDecorView());
        } else {
            setWindowView(cv1Var.getParentLayout().getWindow().getDecorView());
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
    @Override // lu3, org.telegram.ui.Components.EditTextBoldCursor, pu3, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        fo3 fo3Var;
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
        fo3 fo3Var2 = chatActivityEnterView2.z6;
        if (fo3Var2 == null || !fo3Var2.d) {
            on3 on3Var = chatActivityEnterView2.j1;
            if (on3Var == null) {
                fo3Var = null;
                z = fo3Var == null && fo3Var.d && getLayout() != null;
                float totalPaddingLeft = getTotalPaddingLeft();
                float offsetY = getOffsetY() + getTotalPaddingTop();
                if (z) {
                    canvas2 = canvas;
                    i = -1;
                } else {
                    int width = getLayout().getWidth();
                    int height = getLayout().getHeight();
                    fo3Var.getClass();
                    canvas2 = canvas;
                    i = canvas2.saveLayer(totalPaddingLeft - hl.M(8.0f), offsetY - hl.M(40.0f), width + totalPaddingLeft + hl.M(8.0f), hl.M(40.0f) + height + offsetY, null);
                }
                super.onDraw(canvas);
                if (z) {
                    chatActivityEnterView = chatActivityEnterView2;
                } else {
                    int width2 = getLayout().getWidth();
                    int height2 = getLayout().getHeight();
                    LinearGradient linearGradient = fo3Var.r;
                    wx1 wx1Var = fo3Var.b;
                    int[] iArr = fo3Var.A;
                    LinearGradient linearGradient2 = fo3Var.s;
                    float f7 = fo3Var.B;
                    Paint paint = fo3Var.q;
                    LinearGradient linearGradient3 = fo3Var.t;
                    Paint paint2 = fo3Var.p;
                    hza hzaVar = fo3Var.c;
                    int i5 = i;
                    if (fo3Var.I) {
                        i2 = width2;
                    } else {
                        fo3Var.I = true;
                        i2 = width2;
                        if (fo3Var.D) {
                            fo3Var.e = SystemClock.uptimeMillis();
                        }
                        Runnable runnable = fo3Var.H;
                        fo3Var.H = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    float uptimeMillis = (SystemClock.uptimeMillis() - fo3Var.e) / 1000.0f;
                    float d = fo3Var.d(uptimeMillis);
                    float d2 = fo3Var.d(uptimeMillis - fo3Var.F);
                    float f8 = -hl.M(8.0f);
                    float f9 = -hl.M(40.0f);
                    float M = hl.M(8.0f) + i2;
                    float M2 = hl.M(40.0f) + height2;
                    canvas2.save();
                    canvas2.translate(totalPaddingLeft, offsetY);
                    if (fo3Var.C) {
                        float d3 = fo3Var.d(uptimeMillis - 0.28f);
                        f3 = 1.0f;
                        f = M;
                        fo3Var.e(linearGradient3, d3, Math.max(d3 + 1.0f, fo3Var.d(uptimeMillis - 0.12f)));
                        f2 = M2;
                        float f10 = uptimeMillis - (fo3Var.a / 1000.0f);
                        paint.setAlpha(f10 <= 0.0f ? lq7.d4 : (int) (Math.max(0.0f, 1.0f - (f10 / 0.18f)) * 255.0f));
                    } else {
                        f = M;
                        f2 = M2;
                        f3 = 1.0f;
                        fo3Var.e(linearGradient3, d2 - hl.M(48.0f), d2);
                    }
                    paint.setShader(linearGradient3);
                    chatActivityEnterView = chatActivityEnterView2;
                    float f11 = f;
                    float f12 = f2;
                    canvas.drawRect(f8, f9, f11, f12, paint);
                    if (fo3Var.C) {
                        float f13 = fo3Var.E;
                        fo3Var.e(linearGradient2, d - f13, f13 + d);
                    } else {
                        fo3Var.e(linearGradient2, d2 - f7, d2);
                    }
                    paint2.setShader(linearGradient2);
                    canvas.drawRect(f8, f9, f11, f12, paint2);
                    canvas.restore();
                    canvas.restoreToCount(i5);
                    wx1Var.getLocationInWindow(iArr);
                    fo3Var.z = fo3Var.y - ((tn8.A(wx1Var) ? wx1Var.getOffsetY() : 0.0f) + ((wx1Var.getTotalPaddingTop() + iArr[1]) - wx1Var.getScrollY()));
                    canvas.save();
                    canvas.translate(totalPaddingLeft, offsetY + fo3Var.z);
                    if (fo3Var.h != null) {
                        if (d - (fo3Var.C ? fo3Var.E : f7) < fo3Var.g) {
                            int saveLayer = canvas.saveLayer(f8, fo3Var.w - hl.M(2.0f), Math.max(f11, fo3Var.h.getWidth()), hl.M(2.0f) + fo3Var.w + fo3Var.x, null);
                            f4 = 0.0f;
                            canvas.drawBitmap(fo3Var.h, 0.0f, 0.0f, fo3Var.o);
                            if (fo3Var.C) {
                                float f14 = fo3Var.E;
                                fo3Var.e(linearGradient, d - f14, f14 + d);
                            } else {
                                fo3Var.e(linearGradient, d, d + f7);
                            }
                            paint2.setShader(linearGradient);
                            canvas.drawRect(f8, f9, Math.max(f11, fo3Var.h.getWidth()), Math.max(f12, hl.M(40.0f) + fo3Var.h.getHeight()), paint2);
                            canvas.restoreToCount(saveLayer);
                            float f15 = hl.p;
                            float max = Math.max(0.05f, (fo3Var.a - (SystemClock.uptimeMillis() - fo3Var.e)) / 1000.0f);
                            while (true) {
                                i3 = fo3Var.m;
                                if (i3 < fo3Var.k) {
                                    break;
                                }
                                float[] fArr = fo3Var.i;
                                int i6 = i3 * 3;
                                if (fArr[i6 + 2] > d) {
                                    break;
                                }
                                fo3Var.m = i3 + 1;
                                if (!fo3Var.C) {
                                    hzaVar.h(fArr[i6], fArr[i6 + 1], ((hzaVar.d() * 34.0f) + 10.0f) * f15, (-((hzaVar.d() * 20.0f) + 6.0f)) * f15, Math.min(max, (hzaVar.d() * 0.3f) + 0.26f), 0.0f);
                                } else if (hzaVar.d() >= 0.45f) {
                                    float[] fArr2 = fo3Var.i;
                                    hzaVar.h(fArr2[i6], fArr2[i6 + 1], ((hzaVar.d() * 60.0f) + 26.0f) * f15, (-((hzaVar.d() * 44.0f) + 10.0f)) * f15, Math.min(max, (hzaVar.d() * 0.14f) + 0.12f), 0.0f);
                                }
                            }
                            while (true) {
                                i4 = fo3Var.n;
                                if (i4 < fo3Var.l) {
                                    break;
                                }
                                float[] fArr3 = fo3Var.j;
                                int i7 = i4 * 3;
                                if (fArr3[i7 + 2] > d) {
                                    break;
                                }
                                float f16 = fArr3[i7];
                                int i8 = i7 + 1;
                                float f17 = fArr3[i8] - fo3Var.z;
                                fo3Var.n = i4 + 1;
                                float scrollY = wx1Var.getScrollY();
                                if (fo3Var.j[i8] >= scrollY - hl.M(2.0f) && fo3Var.j[i8] <= scrollY + fo3Var.x + hl.M(2.0f)) {
                                    hzaVar.i((((hzaVar.d() * 16.0f) + 6.0f) * f15) + f16, ((hzaVar.d() - 0.5f) * 14.0f * f15) + f17, f16, f17, Math.min(max, (hzaVar.d() * 0.08f) + fo3Var.F + 0.04f));
                                }
                            }
                            hzaVar.b(canvas, f3);
                            canvas.restore();
                            f5 = uptimeMillis * 1000.0f;
                            f6 = fo3Var.a;
                            if (fo3Var.C) {
                                f4 = 180.0f;
                            }
                            if (f5 < f6 + f4) {
                                fo3Var.c();
                            } else {
                                wx1Var.invalidate();
                            }
                        }
                    }
                    f4 = 0.0f;
                    float f152 = hl.p;
                    float max2 = Math.max(0.05f, (fo3Var.a - (SystemClock.uptimeMillis() - fo3Var.e)) / 1000.0f);
                    while (true) {
                        i3 = fo3Var.m;
                        if (i3 < fo3Var.k) {
                        }
                    }
                    while (true) {
                        i4 = fo3Var.n;
                        if (i4 < fo3Var.l) {
                        }
                    }
                    hzaVar.b(canvas, f3);
                    canvas.restore();
                    f5 = uptimeMillis * 1000.0f;
                    f6 = fo3Var.a;
                    if (fo3Var.C) {
                    }
                    if (f5 < f6 + f4) {
                    }
                }
                if (getLayout() == null && this.h2) {
                    this.h2 = false;
                    chatActivityEnterView.P(true);
                    return;
                }
            }
            fo3Var2 = on3Var.a;
        }
        fo3Var = fo3Var2;
        if (fo3Var == null) {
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

    @Override // zy1, lu3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.l2;
        if (chatActivityEnterView.U != chatActivityEnterView.F0.getLineCount()) {
            boolean z = false;
            chatActivityEnterView.d2((chatActivityEnterView.F0.getLineCount() <= 2 || chatActivityEnterView.F0.getText() == null || TextUtils.isEmpty(chatActivityEnterView.F0.getText().toString().trim())) ? false : true);
            if (chatActivityEnterView.F0.getLineCount() > 2 && chatActivityEnterView.F0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.F0.getText().toString().trim())) {
                z = true;
            }
            chatActivityEnterView.k2(z);
        }
    }

    @Override // zy1, lu3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            int i2 = ChatActivityEnterView.X7;
            ChatActivityEnterView chatActivityEnterView = this.l2;
            if (chatActivityEnterView.F0 != null) {
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) chatActivityEnterView.getContext().getSystemService("clipboard");
                    ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() >= 1 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                        String htmlText = primaryClip.getItemAt(0).getHtmlText();
                        if (!TextUtils.isEmpty(htmlText)) {
                            HashMap hashMap = new HashMap();
                            ArrayList z = lm9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (jn9.d(z, hashMap)) {
                                    ef7.s1(chatActivityEnterView.R);
                                    boolean z2 = g11.a;
                                    int max = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                    chatActivityEnterView.r1(chatActivityEnterView.F0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.F0.getText().subSequence(Math.max(max, min), chatActivityEnterView.F0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jn9.f(z, false));
                                bw3.m(spannableStringBuilder, chatActivityEnterView.F0.getPaint().getFontMetricsInt(), false, null, 0);
                                hm[] hmVarArr = (hm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hm.class);
                                if (hmVarArr != null) {
                                    for (hm hmVar : hmVarArr) {
                                        hmVar.applyFontMetrics(chatActivityEnterView.F0.getPaint().getFontMetricsInt(), wl.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                e59[] e59VarArr = (e59[]) chatActivityEnterView.F0.getText().getSpans(max2, min2, e59.class);
                                if (e59VarArr == null || e59VarArr.length <= 0) {
                                    f59.c(spannableStringBuilder);
                                } else {
                                    e59[] e59VarArr2 = (e59[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), e59.class);
                                    for (int i3 = 0; i3 < e59VarArr2.length; i3++) {
                                        spannableStringBuilder.removeSpan(e59VarArr2[i3]);
                                        spannableStringBuilder.removeSpan(e59VarArr2[i3].a);
                                    }
                                }
                                wx1 wx1Var = chatActivityEnterView.F0;
                                wx1Var.setText(wx1Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.F0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.F0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // zy1, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.l2;
        if (!chatActivityEnterView.z()) {
            if (motionEvent.getAction() == 0 && chatActivityEnterView.O3 != null) {
                vsb.l(this, 36, xrb.mg, chatActivityEnterView.K4);
                chatActivityEnterView.O3.X0();
            }
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.i2 = motionEvent.getX();
            this.j2 = motionEvent.getY();
            this.k2 = true;
        } else if (this.k2 && motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getX() - this.i2) > hl.e || Math.abs(motionEvent.getY() - this.j2) > hl.e) {
                this.k2 = false;
            }
        } else if (this.k2) {
            if (chatActivityEnterView.O3 != null) {
                vsb.l(this, 36, xrb.mg, chatActivityEnterView.K4);
                chatActivityEnterView.O3.X0();
            }
            wx1 wx1Var = chatActivityEnterView.F0;
            if (wx1Var != null && !hl.F3(wx1Var)) {
                chatActivityEnterView.F0.clearFocus();
                chatActivityEnterView.F0.requestFocus();
            }
        }
        return this.k2;
    }

    @Override // zy1, pu3
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.l2.n2.invalidate();
    }
}
