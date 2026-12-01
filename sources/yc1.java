// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yc1 extends xqb {
    public final ArrayList D0;
    public pcb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public wc1 J0;
    public vc1 K0;
    public vhc L0;
    public vhc M0;
    public final p1 N0;
    public xc1 O0;
    public float P0;

    public yc1(Context context, PointF pointF, int i, llb llbVar) {
        super(context, pointF, i, "", llbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new b7(this, (byte) 4));
    }

    public static void v(uv3 uv3Var, int i) {
        if (i != 3) {
            uv3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            float textSize = uv3Var.getTextSize();
            uv3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, TLObject.FLAG_31);
        }
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<pcb> getSegments() {
        return this.D0;
    }

    @Override // xqb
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

    @Override // xqb
    public final void q() {
        if (!this.G0) {
            this.G0 = true;
            getEditText().setSpokenWords(null);
            vhc vhcVar = this.L0;
            if (vhcVar != null) {
                vhcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override // xqb
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            vhc vhcVar = this.L0;
            if (vhcVar != null) {
                vhcVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override // xqb
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override // xqb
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

    @Override // xqb
    public void setMaxWidth(int i) {
        this.I0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(vhc vhcVar) {
        this.L0 = vhcVar;
    }

    public void setOnSeek(vhc vhcVar) {
        this.M0 = vhcVar;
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

    public void setSegments(ArrayList<pcb> arrayList) {
        ArrayList<pcb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        pcb pcbVar = this.E0;
        if (pcbVar != null && !arrayList2.contains(pcbVar) && !this.G0) {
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

    @Override // xqb
    public final void t() {
        uv3 editText = getEditText();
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
        pcb pcbVar = new pcb();
        pcbVar.a = j;
        pcbVar.b = j2;
        pcbVar.c = str;
        pcbVar.d = iArr;
        pcbVar.e = true;
        this.D0.add(pcbVar);
    }

    public final pcb w(int i) {
        int i2;
        pcb pcbVar = this.E0;
        ArrayList arrayList = this.D0;
        int indexOf = pcbVar == null ? -1 : arrayList.indexOf(pcbVar);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        pcb pcbVar2 = (pcb) arrayList.get(i2);
        xc1 xc1Var = this.O0;
        if (xc1Var != null) {
            long D = ((tc1) ((sed) xc1Var).a).a.D();
            long y = ((tc1) ((sed) this.O0).a).a.y();
            if (pcbVar2.b <= D) {
                return null;
            }
            if (y > D && pcbVar2.a >= y) {
                return null;
            }
        }
        return pcbVar2;
    }

    public final CharSequence x(int i) {
        pcb w = this.G0 ? w(i) : null;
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
        uv3 uv3Var = new uv3(yc1Var.getContext());
        uv3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i4 = 0;
        uv3Var.setBackgroundColor(0);
        uv3Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        Typeface b = yc1Var.getTypeface() != null ? yc1Var.getTypeface().b() : null;
        if (b != null) {
            uv3Var.setTypeface(b);
        }
        uv3Var.setTextSize(0, yc1Var.getTextSize());
        uv3Var.setBreakStrategy(0);
        if (yc1Var.getType() != 3) {
            uv3Var.setFrameColor(-16777216);
        }
        uv3Var.setHorizontallyScrolling(false);
        uv3Var.setMaxLines(3);
        int i5 = yc1Var.I0;
        if (i5 > 0) {
            uv3Var.setMaxWidth(i5);
        }
        float f4 = 2.0f;
        float width = (yc1Var.getWidth() / 2.0f) + yc1Var.getX();
        float height = (yc1Var.getHeight() / 2.0f) + yc1Var.getY();
        float scaleX = yc1Var.getScaleX();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            pcb pcbVar = (pcb) arrayList2.get(i6);
            CharSequence charSequence = pcbVar.c;
            String charSequence2 = charSequence == null ? "" : charSequence.toString();
            if (charSequence2.trim().isEmpty()) {
                f = width;
            } else {
                f = width;
                if (pcbVar.b > pcbVar.a) {
                    uv3Var.setText(charSequence2);
                    int i7 = yc1Var.I0;
                    uv3Var.measure(i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31) : i4, i4);
                    int measuredWidth = uv3Var.getMeasuredWidth() + 1;
                    int measuredHeight = uv3Var.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        tjc tjcVar = new tjc();
                        tjcVar.a = (byte) 11;
                        f2 = f4;
                        f3 = height;
                        tjcVar.V = pcbVar.a;
                        tjcVar.W = pcbVar.b;
                        int[] iArr = pcbVar.d;
                        tjcVar.X = iArr == null ? null : (int[]) iArr.clone();
                        tjcVar.j = charSequence2;
                        tjcVar.b = (byte) yc1Var.getType();
                        tjcVar.l = yc1Var.getSwatch().a;
                        tjcVar.m = yc1Var.getTextSize();
                        tjcVar.n = yc1Var.getTypeface();
                        tjcVar.p = yc1Var.getAlign();
                        tjcVar.q = measuredWidth;
                        tjcVar.r = measuredHeight;
                        float f5 = measuredWidth;
                        float f6 = f5 * scaleX;
                        float f7 = i3;
                        tjcVar.f = f6 / f7;
                        float f8 = measuredHeight;
                        float f9 = f8 * scaleX;
                        float f10 = i2;
                        tjcVar.g = f9 / f10;
                        tjcVar.c = (f - (f6 / f2)) / f7;
                        tjcVar.d = (f3 - (f9 / f2)) / f10;
                        tjcVar.e = (float) ((-yc1Var.getRotation()) * 0.017453292519943295d);
                        tjcVar.y = f / f7;
                        tjcVar.z = f3 / f10;
                        tjcVar.w = f5 / f7;
                        tjcVar.x = f8 / f10;
                        tjcVar.v = scaleX;
                        arrayList.add(tjcVar);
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
        pcb pcbVar;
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
                pcbVar = null;
                break;
            }
            pcbVar = (pcb) arrayList.get(i);
            if (j >= pcbVar.a && j < pcbVar.b) {
                break;
            } else {
                i++;
            }
        }
        vc1 vc1Var = this.K0;
        if (vc1Var != null) {
            if (pcbVar == null) {
                scb scbVar = (scb) ((ng0) vc1Var).b;
                if (scbVar.o && !scbVar.h && !scbVar.e(scb.a(j))) {
                    scbVar.f();
                    z = true;
                    setLoading(z);
                }
            }
            z = false;
            setLoading(z);
        }
        if (pcbVar == null || (charSequence = pcbVar.c) == null) {
            charSequence = "";
        }
        if (pcbVar != this.E0 || !TextUtils.equals(charSequence, getText())) {
            this.E0 = pcbVar;
            this.H0 = true;
            setText(charSequence);
            this.H0 = false;
        }
        getEditText().setSpokenWords(pcbVar != null ? pcbVar.d : null);
        getEditText().A(j);
    }
}
