// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vd1 extends hyb {
    public final ArrayList D0;
    public tjb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public td1 J0;
    public sd1 K0;
    public cqc L0;
    public cqc M0;
    public final p1 N0;
    public ud1 O0;
    public float P0;

    public vd1(Context context, PointF pointF, int i, vsb vsbVar) {
        super(context, pointF, i, "", vsbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 4));
    }

    public static void v(ox3 ox3Var, int i) {
        if (i != 3) {
            ox3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = ox3Var.getTextSize();
            ox3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<tjb> getSegments() {
        return this.D0;
    }

    @Override // hyb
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

    @Override // hyb
    public final void q() {
        if (!this.G0) {
            this.G0 = true;
            getEditText().setSpokenWords(null);
            cqc cqcVar = this.L0;
            if (cqcVar != null) {
                cqcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // hyb
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            cqc cqcVar = this.L0;
            if (cqcVar != null) {
                cqcVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // hyb
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // hyb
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

    @Override // hyb
    public void setMaxWidth(int i) {
        this.I0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(cqc cqcVar) {
        this.L0 = cqcVar;
    }

    public void setOnSeek(cqc cqcVar) {
        this.M0 = cqcVar;
    }

    public void setPendingProvider(sd1 sd1Var) {
        this.K0 = sd1Var;
    }

    public void setPositionProvider(td1 td1Var) {
        this.J0 = td1Var;
    }

    public void setRangeProvider(ud1 ud1Var) {
        this.O0 = ud1Var;
    }

    public void setSegments(ArrayList<tjb> arrayList) {
        ArrayList<tjb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        tjb tjbVar = this.E0;
        if (tjbVar != null && !arrayList2.contains(tjbVar) && !this.G0) {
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

    @Override // hyb
    public final void t() {
        ox3 editText = getEditText();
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
        tjb tjbVar = new tjb();
        tjbVar.a = j;
        tjbVar.b = j2;
        tjbVar.c = str;
        tjbVar.d = iArr;
        tjbVar.e = true;
        this.D0.add(tjbVar);
    }

    public final tjb w(int i) {
        int i2;
        tjb tjbVar = this.E0;
        ArrayList arrayList = this.D0;
        int indexOf = tjbVar == null ? -1 : arrayList.indexOf(tjbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        tjb tjbVar2 = (tjb) arrayList.get(i2);
        ud1 ud1Var = this.O0;
        if (ud1Var != null) {
            long i0 = ((qd1) ((mnd) ud1Var).b).a.i0();
            long W = ((qd1) ((mnd) this.O0).b).a.W();
            if (tjbVar2.b <= i0) {
                return null;
            }
            if (W > i0 && tjbVar2.a >= W) {
                return null;
            }
        }
        return tjbVar2;
    }

    public final CharSequence x(int i) {
        tjb w = this.G0 ? w(i) : null;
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
        vd1 vd1Var = this;
        int i3 = i;
        ArrayList arrayList2 = vd1Var.D0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        ox3 ox3Var = new ox3(vd1Var.getContext());
        ox3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        ox3Var.setBackgroundColor(0);
        ox3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        Typeface b = vd1Var.getTypeface() != null ? vd1Var.getTypeface().b() : null;
        if (b != null) {
            ox3Var.setTypeface(b);
        }
        ox3Var.setTextSize(0, vd1Var.getTextSize());
        ox3Var.setBreakStrategy(0);
        if (vd1Var.getType() != 3) {
            ox3Var.setFrameColor(-16777216);
        }
        ox3Var.setHorizontallyScrolling(false);
        ox3Var.setMaxLines(3);
        int i5 = vd1Var.I0;
        if (i5 > 0) {
            ox3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (vd1Var.getWidth() / 2.0f) + vd1Var.getX();
        float height = (vd1Var.getHeight() / 2.0f) + vd1Var.getY();
        float scaleX = vd1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            tjb tjbVar = (tjb) arrayList2.get(i6);
            CharSequence charSequence = tjbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (tjbVar.b > tjbVar.a) {
                    ox3Var.setText(charSequence2);
                    int i7 = vd1Var.I0;
                    ox3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = ox3Var.getMeasuredWidth() + 1;
                    int measuredHeight = ox3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        dsc dscVar = new dsc();
                        dscVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        dscVar.V = tjbVar.a;
                        dscVar.W = tjbVar.b;
                        int[] iArr = tjbVar.d;
                        dscVar.X = iArr == null ? null : (int[]) iArr.clone();
                        dscVar.j = charSequence2;
                        dscVar.b = (byte) vd1Var.getType();
                        dscVar.l = vd1Var.getSwatch().a;
                        dscVar.m = vd1Var.getTextSize();
                        dscVar.n = vd1Var.getTypeface();
                        dscVar.p = vd1Var.getAlign();
                        dscVar.q = measuredWidth;
                        dscVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        dscVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        dscVar.g = f9 / f10;
                        dscVar.c = (f - (f6 / f2)) / f7;
                        dscVar.d = (f3 - (f9 / f2)) / f10;
                        dscVar.e = (float) ((-vd1Var.getRotation()) * 0.017453292519943295d);
                        dscVar.y = f / f7;
                        dscVar.z = f3 / f10;
                        dscVar.w = f5 / f7;
                        dscVar.x = f8 / f10;
                        dscVar.v = scaleX;
                        arrayList.add(dscVar);
                        i6++;
                        vd1Var = this;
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
            vd1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        td1 td1Var;
        tjb tjbVar;
        CharSequence charSequence;
        if (this.G0 || (td1Var = this.J0) == null || this.s) {
            return;
        }
        long j = td1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i >= arrayList.size()) {
                tjbVar = null;
                break;
            }
            tjbVar = (tjb) arrayList.get(i);
            if (j >= tjbVar.a && j < tjbVar.b) {
                break;
            } else {
                i++;
            }
        }
        sd1 sd1Var = this.K0;
        if (sd1Var != null) {
            setLoading(tjbVar == null && ((wjb) ((mh0) sd1Var).b).m(j));
        }
        if (tjbVar == null || (charSequence = tjbVar.c) == null) {
            charSequence = "";
        }
        if (tjbVar != this.E0 || !TextUtils.equals(charSequence, getText())) {
            this.E0 = tjbVar;
            this.H0 = true;
            setText(charSequence);
            this.H0 = false;
        }
        getEditText().setSpokenWords(tjbVar != null ? tjbVar.d : null);
        getEditText().B(j);
    }
}
