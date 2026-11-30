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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wx1 extends zy1 {
    public boolean h2;
    public float i2;
    public float j2;
    public boolean k2;
    public final /* synthetic */ ChatActivityEnterView l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx1(ChatActivityEnterView chatActivityEnterView, Context context, kqb kqbVar) {
        super(chatActivityEnterView, context, kqbVar);
        this.l2 = chatActivityEnterView;
        this.h2 = true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, lu3, android.widget.TextView, android.view.View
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
    @Override // hu3, org.telegram.ui.Components.EditTextBoldCursor, lu3, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        co3 co3Var;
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
        co3 co3Var2 = chatActivityEnterView2.z6;
        if (co3Var2 == null || !co3Var2.d) {
            ln3 ln3Var = chatActivityEnterView2.j1;
            if (ln3Var == null) {
                co3Var = null;
                z = co3Var == null && co3Var.d && getLayout() != null;
                float totalPaddingLeft = getTotalPaddingLeft();
                float offsetY = getOffsetY() + getTotalPaddingTop();
                if (z) {
                    canvas2 = canvas;
                    i = -1;
                } else {
                    int width = getLayout().getWidth();
                    int height = getLayout().getHeight();
                    co3Var.getClass();
                    canvas2 = canvas;
                    i = canvas2.saveLayer(totalPaddingLeft - gl.M(8.0f), offsetY - gl.M(40.0f), width + totalPaddingLeft + gl.M(8.0f), gl.M(40.0f) + height + offsetY, null);
                }
                super.onDraw(canvas);
                if (z) {
                    chatActivityEnterView = chatActivityEnterView2;
                } else {
                    int width2 = getLayout().getWidth();
                    int height2 = getLayout().getHeight();
                    LinearGradient linearGradient = co3Var.r;
                    wx1 wx1Var = co3Var.b;
                    int[] iArr = co3Var.A;
                    LinearGradient linearGradient2 = co3Var.s;
                    float f7 = co3Var.B;
                    Paint paint = co3Var.q;
                    LinearGradient linearGradient3 = co3Var.t;
                    Paint paint2 = co3Var.p;
                    aya ayaVar = co3Var.c;
                    int i5 = i;
                    if (co3Var.I) {
                        i2 = width2;
                    } else {
                        co3Var.I = true;
                        i2 = width2;
                        if (co3Var.D) {
                            co3Var.e = SystemClock.uptimeMillis();
                        }
                        Runnable runnable = co3Var.H;
                        co3Var.H = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    float uptimeMillis = (SystemClock.uptimeMillis() - co3Var.e) / 1000.0f;
                    float d = co3Var.d(uptimeMillis);
                    float d2 = co3Var.d(uptimeMillis - co3Var.F);
                    float f8 = -gl.M(8.0f);
                    float f9 = -gl.M(40.0f);
                    float M = gl.M(8.0f) + i2;
                    float M2 = gl.M(40.0f) + height2;
                    canvas2.save();
                    canvas2.translate(totalPaddingLeft, offsetY);
                    if (co3Var.C) {
                        float d3 = co3Var.d(uptimeMillis - 0.28f);
                        f3 = 1.0f;
                        f = M;
                        co3Var.e(linearGradient3, d3, Math.max(d3 + 1.0f, co3Var.d(uptimeMillis - 0.12f)));
                        f2 = M2;
                        float f10 = uptimeMillis - (co3Var.a / 1000.0f);
                        paint.setAlpha(f10 <= 0.0f ? ep7.d4 : (int) (Math.max(0.0f, 1.0f - (f10 / 0.18f)) * 255.0f));
                    } else {
                        f = M;
                        f2 = M2;
                        f3 = 1.0f;
                        co3Var.e(linearGradient3, d2 - gl.M(48.0f), d2);
                    }
                    paint.setShader(linearGradient3);
                    chatActivityEnterView = chatActivityEnterView2;
                    float f11 = f;
                    float f12 = f2;
                    canvas.drawRect(f8, f9, f11, f12, paint);
                    if (co3Var.C) {
                        float f13 = co3Var.E;
                        co3Var.e(linearGradient2, d - f13, f13 + d);
                    } else {
                        co3Var.e(linearGradient2, d2 - f7, d2);
                    }
                    paint2.setShader(linearGradient2);
                    canvas.drawRect(f8, f9, f11, f12, paint2);
                    canvas.restore();
                    canvas.restoreToCount(i5);
                    wx1Var.getLocationInWindow(iArr);
                    co3Var.z = co3Var.y - ((km8.A(wx1Var) ? wx1Var.getOffsetY() : 0.0f) + ((wx1Var.getTotalPaddingTop() + iArr[1]) - wx1Var.getScrollY()));
                    canvas.save();
                    canvas.translate(totalPaddingLeft, offsetY + co3Var.z);
                    if (co3Var.h != null) {
                        if (d - (co3Var.C ? co3Var.E : f7) < co3Var.g) {
                            int saveLayer = canvas.saveLayer(f8, co3Var.w - gl.M(2.0f), Math.max(f11, co3Var.h.getWidth()), gl.M(2.0f) + co3Var.w + co3Var.x, null);
                            f4 = 0.0f;
                            canvas.drawBitmap(co3Var.h, 0.0f, 0.0f, co3Var.o);
                            if (co3Var.C) {
                                float f14 = co3Var.E;
                                co3Var.e(linearGradient, d - f14, f14 + d);
                            } else {
                                co3Var.e(linearGradient, d, d + f7);
                            }
                            paint2.setShader(linearGradient);
                            canvas.drawRect(f8, f9, Math.max(f11, co3Var.h.getWidth()), Math.max(f12, gl.M(40.0f) + co3Var.h.getHeight()), paint2);
                            canvas.restoreToCount(saveLayer);
                            float f15 = gl.p;
                            float max = Math.max(0.05f, (co3Var.a - (SystemClock.uptimeMillis() - co3Var.e)) / 1000.0f);
                            while (true) {
                                i3 = co3Var.m;
                                if (i3 < co3Var.k) {
                                    break;
                                }
                                float[] fArr = co3Var.i;
                                int i6 = i3 * 3;
                                if (fArr[i6 + 2] > d) {
                                    break;
                                }
                                co3Var.m = i3 + 1;
                                if (!co3Var.C) {
                                    ayaVar.h(fArr[i6], fArr[i6 + 1], ((ayaVar.d() * 34.0f) + 10.0f) * f15, (-((ayaVar.d() * 20.0f) + 6.0f)) * f15, Math.min(max, (ayaVar.d() * 0.3f) + 0.26f), 0.0f);
                                } else if (ayaVar.d() >= 0.45f) {
                                    float[] fArr2 = co3Var.i;
                                    ayaVar.h(fArr2[i6], fArr2[i6 + 1], ((ayaVar.d() * 60.0f) + 26.0f) * f15, (-((ayaVar.d() * 44.0f) + 10.0f)) * f15, Math.min(max, (ayaVar.d() * 0.14f) + 0.12f), 0.0f);
                                }
                            }
                            while (true) {
                                i4 = co3Var.n;
                                if (i4 < co3Var.l) {
                                    break;
                                }
                                float[] fArr3 = co3Var.j;
                                int i7 = i4 * 3;
                                if (fArr3[i7 + 2] > d) {
                                    break;
                                }
                                float f16 = fArr3[i7];
                                int i8 = i7 + 1;
                                float f17 = fArr3[i8] - co3Var.z;
                                co3Var.n = i4 + 1;
                                float scrollY = wx1Var.getScrollY();
                                if (co3Var.j[i8] >= scrollY - gl.M(2.0f) && co3Var.j[i8] <= scrollY + co3Var.x + gl.M(2.0f)) {
                                    ayaVar.i((((ayaVar.d() * 16.0f) + 6.0f) * f15) + f16, ((ayaVar.d() - 0.5f) * 14.0f * f15) + f17, f16, f17, Math.min(max, (ayaVar.d() * 0.08f) + co3Var.F + 0.04f));
                                }
                            }
                            ayaVar.b(canvas, f3);
                            canvas.restore();
                            f5 = uptimeMillis * 1000.0f;
                            f6 = co3Var.a;
                            if (co3Var.C) {
                                f4 = 180.0f;
                            }
                            if (f5 < f6 + f4) {
                                co3Var.c();
                            } else {
                                wx1Var.invalidate();
                            }
                        }
                    }
                    f4 = 0.0f;
                    float f152 = gl.p;
                    float max2 = Math.max(0.05f, (co3Var.a - (SystemClock.uptimeMillis() - co3Var.e)) / 1000.0f);
                    while (true) {
                        i3 = co3Var.m;
                        if (i3 < co3Var.k) {
                        }
                    }
                    while (true) {
                        i4 = co3Var.n;
                        if (i4 < co3Var.l) {
                        }
                    }
                    ayaVar.b(canvas, f3);
                    canvas.restore();
                    f5 = uptimeMillis * 1000.0f;
                    f6 = co3Var.a;
                    if (co3Var.C) {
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
            co3Var2 = ln3Var.a;
        }
        co3Var = co3Var2;
        if (co3Var == null) {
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

    @Override // zy1, hu3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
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

    @Override // zy1, hu3, android.widget.EditText, android.widget.TextView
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
                            ArrayList z = el9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (cm9.d(z, hashMap)) {
                                    ce7.s1(chatActivityEnterView.R);
                                    boolean z2 = g11.a;
                                    int max = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                    chatActivityEnterView.r1(chatActivityEnterView.F0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.F0.getText().subSequence(Math.max(max, min), chatActivityEnterView.F0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cm9.f(z, false));
                                yv3.m(spannableStringBuilder, chatActivityEnterView.F0.getPaint().getFontMetricsInt(), false, null, 0);
                                gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class);
                                if (gmVarArr != null) {
                                    for (gm gmVar : gmVarArr) {
                                        gmVar.applyFontMetrics(chatActivityEnterView.F0.getPaint().getFontMetricsInt(), vl.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                y39[] y39VarArr = (y39[]) chatActivityEnterView.F0.getText().getSpans(max2, min2, y39.class);
                                if (y39VarArr == null || y39VarArr.length <= 0) {
                                    z39.c(spannableStringBuilder);
                                } else {
                                    y39[] y39VarArr2 = (y39[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), y39.class);
                                    for (int i3 = 0; i3 < y39VarArr2.length; i3++) {
                                        spannableStringBuilder.removeSpan(y39VarArr2[i3]);
                                        spannableStringBuilder.removeSpan(y39VarArr2[i3].a);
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
                    yc4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // zy1, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.l2;
        if (!chatActivityEnterView.A()) {
            if (motionEvent.getAction() == 0 && chatActivityEnterView.O3 != null) {
                nrb.l(this, 36, pqb.mg, chatActivityEnterView.K4);
                chatActivityEnterView.O3.X0();
            }
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.i2 = motionEvent.getX();
            this.j2 = motionEvent.getY();
            this.k2 = true;
        } else if (this.k2 && motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getX() - this.i2) > gl.e || Math.abs(motionEvent.getY() - this.j2) > gl.e) {
                this.k2 = false;
            }
        } else if (this.k2) {
            if (chatActivityEnterView.O3 != null) {
                nrb.l(this, 36, pqb.mg, chatActivityEnterView.K4);
                chatActivityEnterView.O3.X0();
            }
            wx1 wx1Var = chatActivityEnterView.F0;
            if (wx1Var != null && !gl.F3(wx1Var)) {
                chatActivityEnterView.F0.clearFocus();
                chatActivityEnterView.F0.requestFocus();
            }
        }
        return this.k2;
    }

    @Override // zy1, lu3
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.l2.n2.invalidate();
    }
}
