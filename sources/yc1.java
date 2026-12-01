// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yc1 extends vqb {
    public final ArrayList D0;
    public ocb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public wc1 J0;
    public vc1 K0;
    public shc L0;
    public shc M0;
    public final p1 N0;
    public xc1 O0;
    public float P0;

    public yc1(Context context, PointF pointF, int i, klb klbVar) {
        super(context, pointF, i, "", klbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new b7(this, (byte) 4));
    }

    public static void v(vv3 vv3Var, int i) {
        if (i != 3) {
            vv3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = vv3Var.getTextSize();
            vv3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<ocb> getSegments() {
        return this.D0;
    }

    @Override // vqb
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

    @Override // vqb
    public final void q() {
        if (!this.G0) {
            this.G0 = true;
            getEditText().setSpokenWords(null);
            shc shcVar = this.L0;
            if (shcVar != null) {
                shcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // vqb
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            shc shcVar = this.L0;
            if (shcVar != null) {
                shcVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // vqb
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // vqb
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

    @Override // vqb
    public void setMaxWidth(int i) {
        this.I0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(shc shcVar) {
        this.L0 = shcVar;
    }

    public void setOnSeek(shc shcVar) {
        this.M0 = shcVar;
    }

    public void setPendingProvider(vc1 vc1Var) {
        this.K0 = vc1Var;
    }

    public void setPositionProvider(wc1 wc1Var) {
        this.J0 = wc1Var;
    }

    public void setRangeProvider(xc1 xc1Var) {
        this.O0 = xc1Var;
    }

    public void setSegments(ArrayList<ocb> arrayList) {
        ArrayList<ocb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        ocb ocbVar = this.E0;
        if (ocbVar != null && !arrayList2.contains(ocbVar) && !this.G0) {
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

    @Override // vqb
    public final void t() {
        vv3 editText = getEditText();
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
        ocb ocbVar = new ocb();
        ocbVar.a = j;
        ocbVar.b = j2;
        ocbVar.c = str;
        ocbVar.d = iArr;
        ocbVar.e = true;
        this.D0.add(ocbVar);
    }

    public final ocb w(int i) {
        int i2;
        ocb ocbVar = this.E0;
        ArrayList arrayList = this.D0;
        int indexOf = ocbVar == null ? -1 : arrayList.indexOf(ocbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        ocb ocbVar2 = (ocb) arrayList.get(i2);
        xc1 xc1Var = this.O0;
        if (xc1Var != null) {
            long D = ((tc1) ((red) xc1Var).a).a.D();
            long y = ((tc1) ((red) this.O0).a).a.y();
            if (ocbVar2.b <= D) {
                return null;
            }
            if (y > D && ocbVar2.a >= y) {
                return null;
            }
        }
        return ocbVar2;
    }

    public final CharSequence x(int i) {
        ocb w = this.G0 ? w(i) : null;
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
        yc1 yc1Var = this;
        int i3 = i;
        ArrayList arrayList2 = yc1Var.D0;
        if (arrayList2.isEmpty() || i3 <= 0 || i2 <= 0) {
            return;
        }
        vv3 vv3Var = new vv3(yc1Var.getContext());
        vv3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        vv3Var.setBackgroundColor(0);
        vv3Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        Typeface b = yc1Var.getTypeface() != null ? yc1Var.getTypeface().b() : null;
        if (b != null) {
            vv3Var.setTypeface(b);
        }
        vv3Var.setTextSize(0, yc1Var.getTextSize());
        vv3Var.setBreakStrategy(0);
        if (yc1Var.getType() != 3) {
            vv3Var.setFrameColor(-16777216);
        }
        vv3Var.setHorizontallyScrolling(false);
        vv3Var.setMaxLines(3);
        int i5 = yc1Var.I0;
        if (i5 > 0) {
            vv3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (yc1Var.getWidth() / 2.0f) + yc1Var.getX();
        float height = (yc1Var.getHeight() / 2.0f) + yc1Var.getY();
        float scaleX = yc1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            ocb ocbVar = (ocb) arrayList2.get(i6);
            CharSequence charSequence = ocbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (ocbVar.b > ocbVar.a) {
                    vv3Var.setText(charSequence2);
                    int i7 = yc1Var.I0;
                    vv3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = vv3Var.getMeasuredWidth() + 1;
                    int measuredHeight = vv3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        qjc qjcVar = new qjc();
                        qjcVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        qjcVar.V = ocbVar.a;
                        qjcVar.W = ocbVar.b;
                        int[] iArr = ocbVar.d;
                        qjcVar.X = iArr == null ? null : (int[]) iArr.clone();
                        qjcVar.j = charSequence2;
                        qjcVar.b = (byte) yc1Var.getType();
                        qjcVar.l = yc1Var.getSwatch().a;
                        qjcVar.m = yc1Var.getTextSize();
                        qjcVar.n = yc1Var.getTypeface();
                        qjcVar.p = yc1Var.getAlign();
                        qjcVar.q = measuredWidth;
                        qjcVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        qjcVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        qjcVar.g = f9 / f10;
                        qjcVar.c = (f - (f6 / f2)) / f7;
                        qjcVar.d = (f3 - (f9 / f2)) / f10;
                        qjcVar.e = (float) ((-yc1Var.getRotation()) * 0.017453292519943295d);
                        qjcVar.y = f / f7;
                        qjcVar.z = f3 / f10;
                        qjcVar.w = f5 / f7;
                        qjcVar.x = f8 / f10;
                        qjcVar.v = scaleX;
                        arrayList.add(qjcVar);
                        i6++;
                        yc1Var = this;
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
            yc1Var = this;
            i3 = i;
            f4 = f2;
            width = f;
            height = f3;
            i4 = 0;
        }
    }

    public final void z() {
        wc1 wc1Var;
        ocb ocbVar;
        CharSequence charSequence;
        boolean z;
        if (this.G0 || (wc1Var = this.J0) == null || this.s) {
            return;
        }
        long j = wc1Var.get();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i >= arrayList.size()) {
                ocbVar = null;
                break;
            }
            ocbVar = (ocb) arrayList.get(i);
            if (j >= ocbVar.a && j < ocbVar.b) {
                break;
            } else {
                i++;
            }
        }
        vc1 vc1Var = this.K0;
        if (vc1Var != null) {
            if (ocbVar == null) {
                rcb rcbVar = (rcb) ((ng0) vc1Var).b;
                if (rcbVar.o && !rcbVar.h && !rcbVar.e(rcb.a(j))) {
                    rcbVar.f();
                    z = true;
                    setLoading(z);
                }
            }
            z = false;
            setLoading(z);
        }
        if (ocbVar == null || (charSequence = ocbVar.c) == null) {
            charSequence = "";
        }
        if (ocbVar != this.E0 || !TextUtils.equals(charSequence, getText())) {
            this.E0 = ocbVar;
            this.H0 = true;
            setText(charSequence);
            this.H0 = false;
        }
        getEditText().setSpokenWords(ocbVar != null ? ocbVar.d : null);
        getEditText().A(j);
    }
}
