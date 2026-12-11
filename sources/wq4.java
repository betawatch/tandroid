// default package

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wq4 extends FrameLayout implements bwb {
    public final boolean a;
    public final CharSequence b;
    public final vq4 c;
    public final zm d;
    public final zm e;
    public final /* synthetic */ xq4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq4(xq4 xq4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = xq4Var;
        this.a = z;
        String M0 = jh6.M0(2131750605, null);
        String M02 = jh6.M0(2131750604, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        vq4 vq4Var = new vq4(context);
        TextPaint textPaint = new TextPaint(1);
        vq4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        vq4Var.b = textPaint2;
        Paint paint = new Paint(1);
        vq4Var.c = paint;
        vq4Var.d = new Path();
        float[] fArr = new float[8];
        vq4Var.e = fArr;
        Paint paint2 = new Paint(1);
        vq4Var.w = paint2;
        Paint paint3 = new Paint(1);
        vq4Var.x = paint3;
        vq4Var.y = new Matrix();
        vq4Var.E = new Matrix();
        int i = jwb.ti;
        textPaint.setColor(jwb.r1(0.8f, jwb.x0(null, i, false)));
        gp9.p(textPaint, am.M(15.33f));
        int i2 = jwb.o6;
        textPaint2.setColor(jwb.x0(null, i2, false));
        gp9.p(textPaint2, am.M(17.0f));
        paint.setColor(jwb.x0(null, jwb.Ii, false));
        ho hoVar = new ho(false, true, true);
        vq4Var.F = hoVar;
        hoVar.n(0.3f, 250L, r63.h);
        hoVar.setCallback(vq4Var);
        hoVar.w(am.M(11.66f));
        hoVar.u(jwb.x0(null, jwb.d6, false));
        hoVar.x(am.o());
        hoVar.b = 1;
        int r1 = jwb.r1(0.8f, jwb.x0(null, i, false));
        int x0 = jwb.x0(null, i2, false);
        ysb ysbVar = new ysb(vq4.a(M0), 15.33f, am.o());
        ysbVar.q(vq4Var);
        ysbVar.a.setColor(r1);
        vq4Var.f = ysbVar;
        CharSequence a = vq4.a(spannableStringBuilder);
        ysb ysbVar2 = new ysb(a, 15.33f, am.o());
        ysbVar2.q(vq4Var);
        TextPaint textPaint3 = ysbVar2.a;
        textPaint3.setColor(x0);
        vq4Var.h = ysbVar2;
        ysbVar2.p(ca7.D5(ay3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        ysbVar2.n(z2 ? 26 : 0);
        ysb ysbVar3 = new ysb(vq4.a(M02), 15.33f, am.o());
        ysbVar3.q(vq4Var);
        ysbVar3.a.setColor(r1);
        vq4Var.n = ysbVar3;
        float M = am.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = am.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, am.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        vq4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, am.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        vq4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = vq4Var;
        addView(vq4Var, b1f.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        zm zmVar = new zm(context);
        this.d = zmVar;
        int i3 = jwb.G6;
        hxb.X(zmVar, i3, null);
        zmVar.setTextSize(1, 20.0f);
        zmVar.setTypeface(am.o());
        zmVar.setGravity(17);
        zmVar.setLineSpacing(am.M(-1.0f), 1.0f);
        CharSequence n = ay3.n(new SpannableStringBuilder(charSequence), zmVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = ca7.E5(n, arrayList, zmVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        zmVar.setText(xq4Var.E0());
        zmVar.setCacheType(z2 ? 26 : 0);
        zmVar.setEmojiColor(jwb.w0(jwb.Di, xq4Var.H0));
        addView(zmVar, b1f.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        zm zmVar2 = new zm(context);
        this.e = zmVar2;
        hxb.X(zmVar2, i3, null);
        zmVar2.setTextSize(1, 14.0f);
        zmVar2.setLines(2);
        zmVar2.setGravity(17);
        zmVar2.setLineSpacing(0.0f, 1.15f);
        addView(zmVar2, b1f.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        xq4 xq4Var = this.f;
        ArrayList arrayList = xq4Var.X1;
        boolean z = xq4Var.S1;
        CharSequence charSequence = this.b;
        zm zmVar = this.e;
        if (z) {
            zmVar.setText(am.U2(jh6.V(null, null, 2131750591, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                zmVar.setText(am.U2(jh6.V(null, null, 2131750595, charSequence)));
                return;
            } else {
                zmVar.setText(am.U2(jh6.V(null, null, 2131750596, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        vq4 vq4Var = this.c;
        vq4Var.F.t(size > 0 ? gp9.k(size, "+") : "", false, true);
        vq4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            zmVar.setText(am.U2(jh6.V(null, null, 2131750595, charSequence)));
        } else {
            zmVar.setText(am.U2(jh6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(172.0f), TLObject.FLAG_30));
    }

    @Override // bwb
    public final void updateColors() {
        try {
            zm zmVar = this.d;
            if (zmVar != null) {
                int i = jwb.Di;
                xq4 xq4Var = this.f;
                int i2 = xq4.w2;
                zmVar.setEmojiColor(jwb.w0(i, xq4Var.H0));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
