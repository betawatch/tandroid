// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yd1 extends awb {
    public final ArrayList D0;
    public uhb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public wd1 J0;
    public vd1 K0;
    public cnc L0;
    public cnc M0;
    public final p1 N0;
    public xd1 O0;
    public float P0;

    public yd1(Context context, PointF pointF, int i, pqb pqbVar) {
        super(context, pointF, i, "", pqbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 4));
    }

    public static void v(nx3 nx3Var, int i) {
        if (i != 3) {
            nx3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = nx3Var.getTextSize();
            nx3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<uhb> getSegments() {
        return this.D0;
    }

    @Override // awb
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

    @Override // awb
    public final void q() {
        if (!this.G0) {
            this.G0 = true;
            getEditText().setSpokenWords(null);
            cnc cncVar = this.L0;
            if (cncVar != null) {
                cncVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // awb
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            cnc cncVar = this.L0;
            if (cncVar != null) {
                cncVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // awb
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // awb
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

    @Override // awb
    public void setMaxWidth(int i) {
        this.I0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(cnc cncVar) {
        this.L0 = cncVar;
    }

    public void setOnSeek(cnc cncVar) {
        this.M0 = cncVar;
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

    public void setSegments(ArrayList<uhb> arrayList) {
        ArrayList<uhb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        uhb uhbVar = this.E0;
        if (uhbVar != null && !arrayList2.contains(uhbVar) && !this.G0) {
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

    @Override // awb
    public final void t() {
        nx3 editText = getEditText();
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
        uhb uhbVar = new uhb();
        uhbVar.a = j;
        uhbVar.b = j2;
        uhbVar.c = str;
        uhbVar.d = iArr;
        uhbVar.e = true;
        this.D0.add(uhbVar);
    }

    public final uhb w(int i) {
        int i2;
        uhb uhbVar = this.E0;
        ArrayList arrayList = this.D0;
        int indexOf = uhbVar == null ? -1 : arrayList.indexOf(uhbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        uhb uhbVar2 = (uhb) arrayList.get(i2);
        xd1 xd1Var = this.O0;
        if (xd1Var != null) {
            long T = ((td1) ((ekd) xd1Var).a).a.T();
            long K = ((td1) ((ekd) this.O0).a).a.K();
            if (uhbVar2.b <= T) {
                return null;
            }
            if (K > T && uhbVar2.a >= K) {
                return null;
            }
        }
        return uhbVar2;
    }

    public final CharSequence x(int i) {
        uhb w = this.G0 ? w(i) : null;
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
        nx3 nx3Var = new nx3(yd1Var.getContext());
        nx3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        nx3Var.setBackgroundColor(0);
        nx3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        Typeface b = yd1Var.getTypeface() != null ? yd1Var.getTypeface().b() : null;
        if (b != null) {
            nx3Var.setTypeface(b);
        }
        nx3Var.setTextSize(0, yd1Var.getTextSize());
        nx3Var.setBreakStrategy(0);
        if (yd1Var.getType() != 3) {
            nx3Var.setFrameColor(-16777216);
        }
        nx3Var.setHorizontallyScrolling(false);
        nx3Var.setMaxLines(3);
        int i5 = yd1Var.I0;
        if (i5 > 0) {
            nx3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (yd1Var.getWidth() / 2.0f) + yd1Var.getX();
        float height = (yd1Var.getHeight() / 2.0f) + yd1Var.getY();
        float scaleX = yd1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            uhb uhbVar = (uhb) arrayList2.get(i6);
            CharSequence charSequence = uhbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (uhbVar.b > uhbVar.a) {
                    nx3Var.setText(charSequence2);
                    int i7 = yd1Var.I0;
                    nx3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = nx3Var.getMeasuredWidth() + 1;
                    int measuredHeight = nx3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        zoc zocVar = new zoc();
                        zocVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        zocVar.V = uhbVar.a;
                        zocVar.W = uhbVar.b;
                        int[] iArr = uhbVar.d;
                        zocVar.X = iArr == null ? null : (int[]) iArr.clone();
                        zocVar.j = charSequence2;
                        zocVar.b = (byte) yd1Var.getType();
                        zocVar.l = yd1Var.getSwatch().a;
                        zocVar.m = yd1Var.getTextSize();
                        zocVar.n = yd1Var.getTypeface();
                        zocVar.p = yd1Var.getAlign();
                        zocVar.q = measuredWidth;
                        zocVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        zocVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        zocVar.g = f9 / f10;
                        zocVar.c = (f - (f6 / f2)) / f7;
                        zocVar.d = (f3 - (f9 / f2)) / f10;
                        zocVar.e = (float) ((-yd1Var.getRotation()) * 0.017453292519943295d);
                        zocVar.y = f / f7;
                        zocVar.z = f3 / f10;
                        zocVar.w = f5 / f7;
                        zocVar.x = f8 / f10;
                        zocVar.v = scaleX;
                        arrayList.add(zocVar);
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
        uhb uhbVar;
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
                uhbVar = null;
                break;
            }
            uhbVar = (uhb) arrayList.get(i);
            if (j >= uhbVar.a && j < uhbVar.b) {
                break;
            } else {
                i++;
            }
        }
        vd1 vd1Var = this.K0;
        if (vd1Var != null) {
            if (uhbVar == null) {
                xhb xhbVar = (xhb) ((mh0) vd1Var).b;
                if (xhbVar.y && !xhbVar.h && !xhbVar.k(xhb.b(j))) {
                    xhbVar.m();
                    z = true;
                    setLoading(z);
                }
            }
            z = false;
            setLoading(z);
        }
        if (uhbVar == null || (charSequence = uhbVar.c) == null) {
            charSequence = "";
        }
        if (uhbVar != this.E0 || !TextUtils.equals(charSequence, getText())) {
            this.E0 = uhbVar;
            this.H0 = true;
            setText(charSequence);
            this.H0 = false;
        }
        getEditText().setSpokenWords(uhbVar != null ? uhbVar.d : null);
        getEditText().B(j);
    }
}
