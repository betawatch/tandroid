// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yd1 extends wvb {
    public final ArrayList D0;
    public phb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public wd1 J0;
    public vd1 K0;
    public xmc L0;
    public xmc M0;
    public final p1 N0;
    public xd1 O0;
    public float P0;

    public yd1(Context context, PointF pointF, int i, jqb jqbVar) {
        super(context, pointF, i, "", jqbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 4));
    }

    public static void v(mx3 mx3Var, int i) {
        if (i != 3) {
            mx3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = mx3Var.getTextSize();
            mx3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<phb> getSegments() {
        return this.D0;
    }

    @Override // wvb
    public float getSelectionWidth() {
        float f = this.P0;
        return f >= 0.0f ? f : super.getSelectionWidth();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p1 p1Var = this.N0;
        removeCallbacks(p1Var);
        postOnAnimation(p1Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.N0);
        super.onDetachedFromWindow();
    }

    @Override // wvb
    public final void q() {
        if (!this.G0) {
            this.G0 = true;
            getEditText().setSpokenWords(null);
            xmc xmcVar = this.L0;
            if (xmcVar != null) {
                xmcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // wvb
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            xmc xmcVar = this.L0;
            if (xmcVar != null) {
                xmcVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // wvb
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // wvb
    public void setBaseFontSize(int i) {
        super.setBaseFontSize(i);
        v(getEditText(), getType());
    }

    public void setLoading(boolean z) {
        if (this.F0 == z) {
            return;
        }
        this.F0 = z;
        t();
    }

    @Override // wvb
    public void setMaxWidth(int i) {
        this.I0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(xmc xmcVar) {
        this.L0 = xmcVar;
    }

    public void setOnSeek(xmc xmcVar) {
        this.M0 = xmcVar;
    }

    public void setPendingProvider(vd1 vd1Var) {
        this.K0 = vd1Var;
    }

    public void setPositionProvider(wd1 wd1Var) {
        this.J0 = wd1Var;
    }

    public void setRangeProvider(xd1 xd1Var) {
        this.O0 = xd1Var;
    }

    public void setSegments(ArrayList<phb> arrayList) {
        ArrayList<phb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        phb phbVar = this.E0;
        if (phbVar != null && !arrayList2.contains(phbVar) && !this.G0) {
            this.E0 = null;
        }
        z();
    }

    public void setSelectionWidth(float f) {
        if (this.P0 == f) {
            return;
        }
        this.P0 = f;
        m();
    }

    @Override // wvb
    public final void t() {
        mx3 editText = getEditText();
        if (editText == null) {
            return;
        }
        if (!this.F0 || editText.getText().length() > 0) {
            editText.setHint((CharSequence) null);
        } else {
            editText.setHint("…");
            editText.setHintTextColor(-1711276033);
        }
    }

    public final void u(long j, long j2, String str, int[] iArr) {
        phb phbVar = new phb();
        phbVar.a = j;
        phbVar.b = j2;
        phbVar.c = str;
        phbVar.d = iArr;
        phbVar.e = true;
        this.D0.add(phbVar);
    }

    public final phb w(int i) {
        int i2;
        phb phbVar = this.E0;
        ArrayList arrayList = this.D0;
        int indexOf = phbVar == null ? -1 : arrayList.indexOf(phbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        phb phbVar2 = (phb) arrayList.get(i2);
        xd1 xd1Var = this.O0;
        if (xd1Var != null) {
            long T = ((td1) ((akd) xd1Var).a).a.T();
            long K = ((td1) ((akd) this.O0).a).a.K();
            if (phbVar2.b <= T) {
                return null;
            }
            if (K > T && phbVar2.a >= K) {
                return null;
            }
        }
        return phbVar2;
    }

    public final CharSequence x(int i) {
        phb w = this.G0 ? w(i) : null;
        if (w == null) {
            return null;
        }
        CharSequence charSequence = w.c;
        return charSequence == null ? "" : charSequence;
    }

    public final void y(int i, int i2, ArrayList arrayList) {
        float f;
        float f2;
        float f3;
        yd1 yd1Var = this;
        int i3 = i;
        ArrayList arrayList2 = yd1Var.D0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        mx3 mx3Var = new mx3(yd1Var.getContext());
        mx3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        mx3Var.setBackgroundColor(0);
        mx3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        Typeface b = yd1Var.getTypeface() != null ? yd1Var.getTypeface().b() : null;
        if (b != null) {
            mx3Var.setTypeface(b);
        }
        mx3Var.setTextSize(0, yd1Var.getTextSize());
        mx3Var.setBreakStrategy(0);
        if (yd1Var.getType() != 3) {
            mx3Var.setFrameColor(-16777216);
        }
        mx3Var.setHorizontallyScrolling(false);
        mx3Var.setMaxLines(3);
        int i5 = yd1Var.I0;
        if (i5 > 0) {
            mx3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (yd1Var.getWidth() / 2.0f) + yd1Var.getX();
        float height = (yd1Var.getHeight() / 2.0f) + yd1Var.getY();
        float scaleX = yd1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            phb phbVar = (phb) arrayList2.get(i6);
            CharSequence charSequence = phbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (phbVar.b > phbVar.a) {
                    mx3Var.setText(charSequence2);
                    int i7 = yd1Var.I0;
                    mx3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = mx3Var.getMeasuredWidth() + 1;
                    int measuredHeight = mx3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        voc vocVar = new voc();
                        vocVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        vocVar.V = phbVar.a;
                        vocVar.W = phbVar.b;
                        int[] iArr = phbVar.d;
                        vocVar.X = iArr == null ? null : (int[]) iArr.clone();
                        vocVar.j = charSequence2;
                        vocVar.b = (byte) yd1Var.getType();
                        vocVar.l = yd1Var.getSwatch().a;
                        vocVar.m = yd1Var.getTextSize();
                        vocVar.n = yd1Var.getTypeface();
                        vocVar.p = yd1Var.getAlign();
                        vocVar.q = measuredWidth;
                        vocVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        vocVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        vocVar.g = f9 / f10;
                        vocVar.c = (f - (f6 / f2)) / f7;
                        vocVar.d = (f3 - (f9 / f2)) / f10;
                        vocVar.e = (float) ((-yd1Var.getRotation()) * 0.017453292519943295d);
                        vocVar.y = f / f7;
                        vocVar.z = f3 / f10;
                        vocVar.w = f5 / f7;
                        vocVar.x = f8 / f10;
                        vocVar.v = scaleX;
                        arrayList.add(vocVar);
                        i6++;
                        yd1Var = this;
                        i3 = i;
                        f4 = f2;
                        width = f;
                        height = f3;
                        i4 = 0;
                    }
                }
            }
            f2 = f4;
            f3 = height;
            i6++;
            yd1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        wd1 wd1Var;
        phb phbVar;
        CharSequence charSequence;
        boolean z;
        if (this.G0 || (wd1Var = this.J0) == null || this.s) {
            return;
        }
        long j = wd1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i >= arrayList.size()) {
                phbVar = null;
                break;
            }
            phbVar = (phb) arrayList.get(i);
            if (j >= phbVar.a && j < phbVar.b) {
                break;
            } else {
                i++;
            }
        }
        vd1 vd1Var = this.K0;
        if (vd1Var != null) {
            if (phbVar == null) {
                shb shbVar = (shb) ((mh0) vd1Var).b;
                if (shbVar.x && !shbVar.h && !shbVar.i(shb.b(j))) {
                    shbVar.j();
                    z = true;
                    setLoading(z);
                }
            }
            z = false;
            setLoading(z);
        }
        if (phbVar == null || (charSequence = phbVar.c) == null) {
            charSequence = "";
        }
        if (phbVar != this.E0 || !TextUtils.equals(charSequence, getText())) {
            this.E0 = phbVar;
            this.H0 = true;
            setText(charSequence);
            this.H0 = false;
        }
        getEditText().setSpokenWords(phbVar != null ? phbVar.d : null);
        getEditText().B(j);
    }
}
