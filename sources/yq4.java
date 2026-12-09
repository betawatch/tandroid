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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yq4 extends FrameLayout implements fwb {
    public final boolean a;
    public final CharSequence b;
    public final xq4 c;
    public final an d;
    public final an e;
    public final /* synthetic */ zq4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq4(zq4 zq4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        this.f = zq4Var;
        this.a = z;
        String M0 = kh6.M0(2131750604, null);
        String M02 = kh6.M0(2131750603, null);
        CharSequence spannableStringBuilder = charSequence == null ? "" : new SpannableStringBuilder(charSequence);
        xq4 xq4Var = new xq4(context);
        TextPaint textPaint = new TextPaint(1);
        xq4Var.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        xq4Var.b = textPaint2;
        Paint paint = new Paint(1);
        xq4Var.c = paint;
        xq4Var.d = new Path();
        float[] fArr = new float[8];
        xq4Var.e = fArr;
        Paint paint2 = new Paint(1);
        xq4Var.w = paint2;
        Paint paint3 = new Paint(1);
        xq4Var.x = paint3;
        xq4Var.y = new Matrix();
        xq4Var.E = new Matrix();
        int i = nwb.ti;
        textPaint.setColor(nwb.r1(0.8f, nwb.x0(null, i, false)));
        op9.p(textPaint, bm.M(15.33f));
        int i2 = nwb.o6;
        textPaint2.setColor(nwb.x0(null, i2, false));
        op9.p(textPaint2, bm.M(17.0f));
        paint.setColor(nwb.x0(null, nwb.Ii, false));
        ho hoVar = new ho(false, true, true);
        xq4Var.F = hoVar;
        hoVar.n(0.3f, 250L, t63.h);
        hoVar.setCallback(xq4Var);
        hoVar.w(bm.M(11.66f));
        hoVar.u(nwb.x0(null, nwb.d6, false));
        hoVar.x(bm.o());
        hoVar.b = 1;
        int r1 = nwb.r1(0.8f, nwb.x0(null, i, false));
        int x0 = nwb.x0(null, i2, false);
        dtb dtbVar = new dtb(xq4.a(M0), 15.33f, bm.o());
        dtbVar.q(xq4Var);
        dtbVar.a.setColor(r1);
        xq4Var.f = dtbVar;
        CharSequence a = xq4.a(spannableStringBuilder);
        dtb dtbVar2 = new dtb(a, 15.33f, bm.o());
        dtbVar2.q(xq4Var);
        TextPaint textPaint3 = dtbVar2.a;
        textPaint3.setColor(x0);
        xq4Var.h = dtbVar2;
        dtbVar2.p(pa7.C5(dy3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        dtbVar2.n(z2 ? 26 : 0);
        dtb dtbVar3 = new dtb(xq4.a(M02), 15.33f, bm.o());
        dtbVar3.q(xq4Var);
        dtbVar3.a.setColor(r1);
        xq4Var.n = dtbVar3;
        float M = bm.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = bm.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, bm.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        xq4Var.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, bm.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        xq4Var.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = xq4Var;
        addView(xq4Var, k1f.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        an anVar = new an(context);
        this.d = anVar;
        int i3 = nwb.G6;
        lxb.X(anVar, i3, null);
        anVar.setTextSize(1, 20.0f);
        anVar.setTypeface(bm.o());
        anVar.setGravity(17);
        anVar.setLineSpacing(bm.M(-1.0f), 1.0f);
        CharSequence n = dy3.n(new SpannableStringBuilder(charSequence), anVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = pa7.D5(n, arrayList, anVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        anVar.setText(zq4Var.E0());
        anVar.setCacheType(z2 ? 26 : 0);
        anVar.setEmojiColor(nwb.w0(nwb.Di, zq4Var.H0));
        addView(anVar, k1f.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        an anVar2 = new an(context);
        this.e = anVar2;
        lxb.X(anVar2, i3, null);
        anVar2.setTextSize(1, 14.0f);
        anVar2.setLines(2);
        anVar2.setGravity(17);
        anVar2.setLineSpacing(0.0f, 1.15f);
        addView(anVar2, k1f.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        zq4 zq4Var = this.f;
        ArrayList arrayList = zq4Var.X1;
        boolean z = zq4Var.S1;
        CharSequence charSequence = this.b;
        an anVar = this.e;
        if (z) {
            anVar.setText(bm.U2(kh6.V(null, null, 2131750590, charSequence)));
            return;
        }
        if (!this.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                anVar.setText(bm.U2(kh6.V(null, null, 2131750594, charSequence)));
                return;
            } else {
                anVar.setText(bm.U2(kh6.V(null, null, 2131750595, charSequence)));
                return;
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        xq4 xq4Var = this.c;
        xq4Var.F.t(size > 0 ? op9.k(size, "+") : "", false, true);
        xq4Var.invalidate();
        if (arrayList == null || arrayList.isEmpty()) {
            anVar.setText(bm.U2(kh6.V(null, null, 2131750594, charSequence)));
        } else {
            anVar.setText(bm.U2(kh6.F("FolderLinkSubtitleChats", arrayList != null ? arrayList.size() : 0, charSequence)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(172.0f), TLObject.FLAG_30));
    }

    @Override // fwb
    public final void updateColors() {
        try {
            an anVar = this.d;
            if (anVar != null) {
                int i = nwb.Di;
                zq4 zq4Var = this.f;
                int i2 = zq4.w2;
                anVar.setEmojiColor(nwb.w0(i, zq4Var.H0));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
