// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class zje extends kke {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override // kke
    public final boolean B() {
        fke fkeVar;
        xu9 xu9Var;
        CharSequence q;
        String str;
        if (!this.u0 || (fkeVar = this.W) == null || ((pd2) fkeVar).getMessageObject() == null || (xu9Var = ((pd2) this.W).getMessageObject().z2) == null || xu9Var.n.isEmpty() || (q = q()) == null || q.length() == 0) {
            return false;
        }
        try {
            str = xu9Var.v(this.u, this.v);
        } catch (Exception e) {
            ug4.g(e, true);
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        nm.f(q, str);
        return true;
    }

    @Override // kke
    public final void D(boolean z) {
        fke fkeVar = this.W;
        if (fkeVar == null || !((pd2) fkeVar).N2() || z) {
            return;
        }
        pd2 pd2Var = (pd2) this.W;
        int j1 = pd2Var.getMessageObject().j1();
        SparseArray sparseArray = this.p0;
        Animator animator = (Animator) sparseArray.get(j1);
        if (animator != null) {
            animator.removeAllListeners();
            animator.cancel();
        }
        pd2Var.setSelectedBackgroundProgress(0.01f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
        ofFloat.addUpdateListener(new ty0(pd2Var, j1, (byte) 4));
        ofFloat.addListener(new bd2(pd2Var, (byte) 1));
        ofFloat.setDuration(300L);
        ofFloat.start();
        sparseArray.put(j1, ofFloat);
    }

    @Override // kke
    public final void K(fke fkeVar, fke fkeVar2) {
        pd2 pd2Var = (pd2) fkeVar;
        pd2 pd2Var2 = (pd2) fkeVar2;
        boolean z = pd2Var2 == null || !(pd2Var2.getMessageObject() == null || pd2Var2.getMessageObject().j1() == pd2Var.getMessageObject().j1());
        this.w = pd2Var.getMessageObject().j1();
        try {
            int i = pd2Var.getMessageObject().k.edit_date;
        } catch (Exception unused) {
        }
        this.U = 0.0f;
        this.q0 = this.r0;
        this.s0 = this.t0;
        this.u0 = this.v0;
        int i2 = this.w;
        SparseArray sparseArray = this.p0;
        Animator animator = (Animator) sparseArray.get(i2);
        if (animator != null) {
            animator.removeAllListeners();
            animator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new e40(this, z, (byte) 10));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            pd2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = apa.a;
        SharedPreferences.Editor edit = mk7.g1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(dc7 dc7Var) {
        try {
            int i = dc7Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == dc7Var.j1()) {
            e(true);
        }
    }

    public final void W(dc7 dc7Var, zb7 zb7Var, Canvas canvas) {
        dc7 messageObject;
        fke fkeVar = this.W;
        if (fkeVar == null || ((pd2) fkeVar).getMessageObject() == null || this.q0 || this.s0 || this.u0 || (messageObject = ((pd2) this.W).getMessageObject()) == null || messageObject.C2 == null || dc7Var.j1() != this.w) {
            return;
        }
        int i = this.u;
        int i2 = zb7Var.n;
        int i3 = this.v - i2;
        int i4 = 0;
        int j = Utilities.j(i - i2, zb7Var.e.getText().length(), 0);
        int j2 = Utilities.j(i3, zb7Var.e.getText().length(), 0);
        if (j != j2) {
            boolean c4 = messageObject.c4();
            Paint paint = this.p;
            Paint paint2 = this.o;
            if (c4) {
                int i5 = yle.Gc;
                paint2.setColor(s(i5));
                paint.setColor(s(i5));
            } else {
                int i6 = yle.fg;
                paint2.setColor(s(i6));
                paint.setColor(s(i6));
            }
            if (zb7Var.M) {
                i4 = nm.M(10.0f);
            } else if (zb7Var.L) {
                i4 = nm.M(0.0f);
            }
            g(canvas, zb7Var.e, j, j2, true, true, i4);
        }
    }

    public final void X(dc7 dc7Var, zb7 zb7Var, Canvas canvas) {
        fke fkeVar;
        if (dc7Var == null || this.q0 || this.s0 || this.u0 || (fkeVar = this.W) == null || ((pd2) fkeVar).getMessageObject() == null || ((pd2) this.W).getMessageObject().j1() != dc7Var.j1()) {
            return;
        }
        int i = this.u;
        int i2 = zb7Var.n;
        int i3 = this.v - i2;
        int i4 = 0;
        int j = Utilities.j(i - i2, zb7Var.e.getText().length(), 0);
        int j2 = Utilities.j(i3, zb7Var.e.getText().length(), 0);
        if (j != j2) {
            boolean c4 = dc7Var.c4();
            Paint paint = this.p;
            Paint paint2 = this.o;
            if (c4) {
                int i5 = yle.Gc;
                paint2.setColor(s(i5));
                paint.setColor(s(i5));
            } else {
                int i6 = yle.fg;
                paint2.setColor(s(i6));
                paint.setColor(s(i6));
            }
            if (zb7Var.M) {
                i4 = nm.M(10.0f);
            } else if (zb7Var.L) {
                i4 = nm.M(0.0f);
            }
            g(canvas, zb7Var.e, j, j2, true, true, i4);
        }
    }

    public final void Y(boolean z, StaticLayout staticLayout, Canvas canvas) {
        if (this.q0) {
            Paint paint = this.p;
            Paint paint2 = this.o;
            if (z) {
                int i = yle.Gc;
                paint2.setColor(s(i));
                paint.setColor(s(i));
            } else {
                int i2 = yle.fg;
                paint2.setColor(s(i2));
                paint.setColor(s(i2));
            }
            g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
        }
    }

    public final void Z(dc7 dc7Var, xu9 xu9Var, Canvas canvas) {
        zje zjeVar;
        Canvas canvas2;
        if (!this.u0 || xu9Var == null) {
            return;
        }
        ArrayList arrayList = xu9Var.n;
        fke fkeVar = this.W;
        if (fkeVar == null || ((pd2) fkeVar).getMessageObject() == null || ((pd2) this.W).getMessageObject().j1() != dc7Var.j1()) {
            return;
        }
        boolean c4 = dc7Var.c4();
        Paint paint = this.p;
        Paint paint2 = this.o;
        if (c4) {
            int i = yle.Gc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = yle.fg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        int i3 = 0;
        while (i3 < arrayList.size()) {
            Layout a = ((ike) arrayList.get(i3)).a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) xu9Var.o.get(i3)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(this.u - intValue, length, 0);
                int j2 = Utilities.j(this.v - intValue, length, 0);
                if (j != j2) {
                    boolean z = this.u >= intValue;
                    boolean z2 = this.v <= intValue + length;
                    canvas.save();
                    canvas.translate(r2.getX(), r2.getY());
                    zjeVar = this;
                    canvas2 = canvas;
                    zjeVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                    canvas2.restore();
                    i3++;
                    this = zjeVar;
                    canvas = canvas2;
                }
            }
            zjeVar = this;
            canvas2 = canvas;
            i3++;
            this = zjeVar;
            canvas = canvas2;
        }
    }

    public final void a0(pd2 pd2Var, int i, int i2) {
        if (pd2Var == null) {
            return;
        }
        this.W = pd2Var;
        this.w = pd2Var.getMessageObject().j1();
        boolean z = ((pd2) this.W).getMessageObject().D == 36 && ((pd2) this.W).getMessageObject().z2 != null;
        this.u0 = z;
        if (z) {
            this.q0 = false;
            this.s0 = false;
        }
        this.u = i;
        this.v = i2;
        v();
        v3i v3iVar = this.D;
        if (v3iVar != null) {
            v3iVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        jke jkeVar = this.C;
        if (jkeVar != null) {
            jkeVar.setVisibility(0);
        }
        S();
    }

    public final void b0(pd2 pd2Var) {
        ArrayList arrayList;
        xu9 xu9Var;
        this.X = pd2Var;
        dc7 messageObject = pd2Var.getMessageObject();
        wd2 wd2Var = pd2Var.Vb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && pd2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, pd2Var.getDescriptionlayout().getWidth() + i, pd2Var.getDescriptionlayout().getHeight() + this.d);
            return;
        }
        if (this.t0 && pd2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, pd2Var.getFactCheckLayout().getWidth() + i2, pd2Var.getFactCheckLayout().getHeight() + this.d);
            return;
        }
        if (this.v0 && messageObject != null && (xu9Var = messageObject.z2) != null && !xu9Var.n.isEmpty()) {
            xu9 xu9Var2 = messageObject.z2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, xu9Var2.C + i3, xu9Var2.t() + i4);
            return;
        }
        if (pd2Var.o2() && pd2Var.getCaptionLayout().f.size() > 0) {
            zb7 zb7Var = (zb7) h50.g(1, pd2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, zb7Var.e.getWidth() + i5, (int) (zb7Var.s(pd2Var.getCaptionLayout().f, wd2Var) + this.d + zb7Var.f + zb7Var.e.getHeight()));
        } else {
            if (messageObject == null || (arrayList = messageObject.C2) == null || arrayList.size() <= 0) {
                this.X = null;
                return;
            }
            zb7 zb7Var2 = (zb7) h50.g(1, messageObject.C2);
            int i6 = this.c;
            rect.set(i6, this.d, zb7Var2.e.getWidth() + i6, (int) (zb7Var2.s(messageObject.C2, wd2Var) + this.d + zb7Var2.f + zb7Var2.e.getHeight()));
        }
    }

    public final void c0(int i, int i2) {
        if (this.a == i && this.b == i2) {
            return;
        }
        this.a = i;
        this.b = i2;
        v();
    }

    @Override // kke
    public final void e(boolean z) {
        super.e(z);
        this.q0 = false;
        this.s0 = false;
        this.u0 = false;
    }

    @Override // kke
    public final void h(int i, wk2 wk2Var, boolean z) {
        pd2 pd2Var = (pd2) (z ? this.X : this.W);
        if (pd2Var == null) {
            wk2Var.d = null;
            return;
        }
        dc7 messageObject = pd2Var.getMessageObject();
        if (this.q0) {
            wk2Var.d = pd2Var.getDescriptionlayout();
            wk2Var.b = 0.0f;
            wk2Var.c = 0.0f;
            wk2Var.a = 0;
            return;
        }
        if (this.s0) {
            wk2Var.d = pd2Var.getFactCheckLayout();
            wk2Var.b = 0.0f;
            wk2Var.c = 0.0f;
            wk2Var.a = 0;
            return;
        }
        if (this.u0) {
            xu9 xu9Var = messageObject != null ? messageObject.z2 : null;
            if (xu9Var != null) {
                ArrayList arrayList = xu9Var.o;
                ArrayList arrayList2 = xu9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (r4 >= arrayList2.size()) {
                            r4 = -1;
                            break;
                        }
                        int intValue = ((Integer) arrayList.get(r4)).intValue();
                        int length = ((ike) arrayList2.get(r4)).a().getText().length();
                        if (i >= intValue && i <= intValue + length) {
                            break;
                        } else {
                            r4++;
                        }
                    }
                    if (r4 < 0) {
                        r4 = arrayList2.size() - 1;
                    }
                    wk2Var.d = ((ike) arrayList2.get(r4)).a();
                    wk2Var.b = r9.getY();
                    wk2Var.c = r9.getX();
                    wk2Var.a = ((Integer) arrayList.get(r4)).intValue();
                    return;
                }
            }
            wk2Var.d = null;
            return;
        }
        if (pd2Var.o2()) {
            ArrayList arrayList3 = pd2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                wk2Var.d = ((zb7) arrayList3.get(0)).e;
                wk2Var.b = r10.f;
                zb7 zb7Var = (zb7) arrayList3.get(0);
                float f = -(zb7Var.o() ? ((int) Math.ceil(r9.e)) - (zb7Var.M ? nm.M(10.0f) : 0) : 0);
                wk2Var.c = f;
                if (zb7Var.L && !zb7Var.M) {
                    wk2Var.c = f + (zb7Var.Y ? nm.M(14.0f) : nm.M(8.0f));
                }
                wk2Var.a = 0;
                return;
            }
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                zb7 zb7Var2 = (zb7) arrayList3.get(i2);
                int i3 = i - zb7Var2.n;
                if (i3 >= 0 && i3 <= zb7Var2.e.getText().length()) {
                    wk2Var.d = zb7Var2.e;
                    wk2Var.b = zb7Var2.r(arrayList3) + zb7Var2.f;
                    float f2 = -(zb7Var2.o() ? ((int) Math.ceil(r9.e)) - (zb7Var2.M ? nm.M(10.0f) : 0) : 0);
                    wk2Var.c = f2;
                    if (zb7Var2.L && !zb7Var2.M) {
                        wk2Var.c = f2 + (zb7Var2.Y ? nm.M(14.0f) : nm.M(8.0f));
                    }
                    wk2Var.a = zb7Var2.n;
                    return;
                }
            }
            wk2Var.d = null;
            return;
        }
        ArrayList arrayList4 = messageObject.C2;
        if (arrayList4 == null) {
            wk2Var.d = null;
            return;
        }
        if (arrayList4.size() == 1) {
            wk2Var.d = ((zb7) messageObject.C2.get(0)).e;
            wk2Var.b = r9.f;
            zb7 zb7Var3 = (zb7) messageObject.C2.get(0);
            float f3 = -(zb7Var3.o() ? ((int) Math.ceil(messageObject.y2)) - (zb7Var3.M ? nm.M(10.0f) : 0) : 0);
            wk2Var.c = f3;
            if (zb7Var3.L && !zb7Var3.M) {
                wk2Var.c = f3 + (zb7Var3.Y ? nm.M(14.0f) : nm.M(8.0f));
            }
            wk2Var.a = 0;
            return;
        }
        for (int i4 = 0; i4 < messageObject.C2.size(); i4++) {
            zb7 zb7Var4 = (zb7) messageObject.C2.get(i4);
            int i5 = i - zb7Var4.n;
            if (i5 >= 0 && i5 <= zb7Var4.e.getText().length()) {
                wk2Var.d = zb7Var4.e;
                wk2Var.b = zb7Var4.r(messageObject.C2) + zb7Var4.f;
                float f4 = -(zb7Var4.o() ? ((int) Math.ceil(messageObject.y2)) - (zb7Var4.M ? nm.M(10.0f) : 0) : 0);
                wk2Var.c = f4;
                if (zb7Var4.L && !zb7Var4.M) {
                    wk2Var.c = f4 + (zb7Var4.Y ? nm.M(14.0f) : nm.M(8.0f));
                }
                wk2Var.a = zb7Var4.n;
                return;
            }
        }
        wk2Var.d = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02f0, code lost:
    
        r2 = nm.M(14.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02fb, code lost:
    
        r7.c = r0 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02f6, code lost:
    
        r2 = nm.M(8.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02fe, code lost:
    
        r7.a = r1.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x02df, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02c7, code lost:
    
        if (r1.L == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02c9, code lost:
    
        r0 = nm.M(0.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02ce, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0303, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x010c, code lost:
    
        if (r6 == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x010e, code lost:
    
        r0 = r6.z2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0112, code lost:
    
        if (r0 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0114, code lost:
    
        r1 = r0.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x011a, code lost:
    
        if (r1.isEmpty() != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x011c, code lost:
    
        r6 = org.telegram.tgnet.TLObject.FLAG_31;
        r8 = 0;
        r9 = -1;
        r12 = -1;
        r13 = org.telegram.tgnet.ConnectionsManager.DEFAULT_DATACENTER_ID;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0128, code lost:
    
        if (r8 >= r1.size()) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x012a, code lost:
    
        r14 = (ike) r1.get(r8);
        r15 = r14.getY();
        r2 = r14.a().getHeight() + r15;
        r5 = r14.getX();
        r10 = r14.a().getWidth() + r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x014c, code lost:
    
        if (r4 < r15) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x014e, code lost:
    
        if (r4 >= r2) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0150, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0153, code lost:
    
        if (r3 < r5) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0155, code lost:
    
        if (r3 >= r10) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0157, code lost:
    
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x015a, code lost:
    
        r14.a().getText();
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0161, code lost:
    
        if (r2 == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0163, code lost:
    
        if (r5 > r3) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0165, code lost:
    
        if (r5 <= r6) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0167, code lost:
    
        r6 = r5;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0169, code lost:
    
        if (r15 == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x016b, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x017d, code lost:
    
        if (r2 >= r13) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x017f, code lost:
    
        r13 = r2;
        r12 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0181, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x016d, code lost:
    
        r2 = java.lang.Math.min(java.lang.Math.abs(r3 - r5), java.lang.Math.abs(r3 - r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0159, code lost:
    
        r15 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0152, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0184, code lost:
    
        r19 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0186, code lost:
    
        if (r9 >= 0) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0188, code lost:
    
        r9 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0189, code lost:
    
        if (r9 >= 0) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x018b, code lost:
    
        r2 = 0;
        r5 = org.telegram.tgnet.ConnectionsManager.DEFAULT_DATACENTER_ID;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0194, code lost:
    
        if (r2 >= r1.size()) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0196, code lost:
    
        r6 = (ike) r1.get(r2);
        r8 = r6.getY();
        r6 = java.lang.Math.min(java.lang.Math.abs(r4 - r8), java.lang.Math.abs(r4 - (r6.a().getHeight() + r8)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x01b9, code lost:
    
        if (r6 >= r5) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01bb, code lost:
    
        r9 = r2;
        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x01bd, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01c0, code lost:
    
        r7.d = ((ike) r1.get(r9)).a();
        r7.b = r1.getY();
        r7.c = r1.getX();
        r7.a = ((java.lang.Integer) r0.o.get(r9)).intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x01ea, code lost:
    
        r19 = -1;
        r7.d = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0111, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x010a, code lost:
    
        if (r18.u0 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e0, code lost:
    
        if (r18.v0 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x01f0, code lost:
    
        r19 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x01fc, code lost:
    
        if (r1.o2() == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x01fe, code lost:
    
        r0 = r1.getCaptionLayout();
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0203, code lost:
    
        r6 = r0.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0209, code lost:
    
        if (r1 >= r6.size()) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x020b, code lost:
    
        r9 = (zb7) r6.get(r1);
        r11 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0218, code lost:
    
        if (r11 < r9.r(r6)) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x022a, code lost:
    
        if (r11 > ((r9.r(r6) + r9.f) + r9.m(r5))) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x022c, code lost:
    
        r7.d = r9.e;
        r7.b = r9.r(r6) + r9.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x023c, code lost:
    
        if (r9.M == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x023e, code lost:
    
        r1 = nm.M(10.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0248, code lost:
    
        if (r9.o() == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x024a, code lost:
    
        r0 = ((int) java.lang.Math.ceil(r0.e)) - r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0255, code lost:
    
        r0 = -r0;
        r7.c = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x025b, code lost:
    
        if (r9.L == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x025f, code lost:
    
        if (r9.M != false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0263, code lost:
    
        if (r9.Y == false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0265, code lost:
    
        r1 = nm.M(14.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0270, code lost:
    
        r7.c = r0 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x026b, code lost:
    
        r1 = nm.M(8.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0273, code lost:
    
        r7.a = r9.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0254, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0243, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0279, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x027c, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0283, code lost:
    
        if (r0 >= r6.C2.size()) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0285, code lost:
    
        r1 = (zb7) r6.C2.get(r0);
        r11 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0296, code lost:
    
        if (r11 < r1.r(r6.C2)) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x02aa, code lost:
    
        if (r11 > ((r1.r(r6.C2) + r1.f) + r1.m(r5))) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02ac, code lost:
    
        r7.d = r1.e;
        r7.b = r1.r(r6.C2) + r1.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02be, code lost:
    
        if (r1.M == false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02c0, code lost:
    
        r0 = nm.M(10.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02d3, code lost:
    
        if (r1.o() == false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02d5, code lost:
    
        r5 = ((int) java.lang.Math.ceil(r6.y2)) - r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02e0, code lost:
    
        r0 = -r5;
        r7.c = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02e6, code lost:
    
        if (r1.L == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02ea, code lost:
    
        if (r1.M != false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02ee, code lost:
    
        if (r1.Y == false) goto L152;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b9  */
    @Override // kke
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int j(int i, int i2, int i3, int i4, fke fkeVar, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        Layout layout;
        float r;
        int i5;
        float f;
        float f2;
        Layout layout2;
        int i6;
        pd2 pd2Var = (pd2) fkeVar;
        if (pd2Var == null) {
            return 0;
        }
        int i7 = i - i3;
        int i8 = i2 - i4;
        if (z) {
            z2 = this.r0;
            z3 = this.t0;
            z4 = this.v0;
        } else {
            z2 = this.q0;
            z3 = this.s0;
            z4 = this.u0;
        }
        if (z2) {
            layout2 = pd2Var.getDescriptionlayout();
        } else {
            if (!z3) {
                if (z4) {
                    xu9 xu9Var = pd2Var.getMessageObject() != null ? pd2Var.getMessageObject().z2 : null;
                    if (xu9Var != null) {
                        ArrayList arrayList = xu9Var.n;
                        if (!arrayList.isEmpty()) {
                            ike ikeVar = (ike) h50.g(1, arrayList);
                            layout = ikeVar.a();
                            f = ikeVar.getY();
                        }
                    }
                    return -1;
                }
                if (pd2Var.o2()) {
                    zb7 zb7Var = (zb7) pd2Var.getCaptionLayout().f.get(pd2Var.getCaptionLayout().f.size() - 1);
                    layout = zb7Var.e;
                    r = zb7Var.r(pd2Var.getCaptionLayout().f);
                    i5 = zb7Var.f;
                } else {
                    zb7 zb7Var2 = (zb7) pd2Var.getMessageObject().C2.get(pd2Var.getMessageObject().C2.size() - 1);
                    layout = zb7Var2.e;
                    r = zb7Var2.r(pd2Var.getMessageObject().C2);
                    i5 = zb7Var2.f;
                }
                f = i5 + r;
                Layout layout3 = layout;
                f2 = f;
                layout2 = layout3;
                if (layout2 != null) {
                    if (i8 < 0) {
                        i8 = 1;
                    }
                    int lineBottom = (int) (f2 + layout2.getLineBottom(layout2.getLineCount() - 1));
                    if (i8 > lineBottom) {
                        i8 = lineBottom - 1;
                    }
                    wd2 wd2Var = pd2Var.Vb;
                    dc7 messageObject = pd2Var.getMessageObject();
                    wk2 wk2Var = this.a0;
                    if (z) {
                        if (!this.r0) {
                            if (!this.t0) {
                            }
                            wk2Var.d = pd2Var.getFactCheckLayout();
                            wk2Var.c = 0.0f;
                            wk2Var.b = 0.0f;
                            wk2Var.a = 0;
                            i6 = -1;
                        }
                        wk2Var.d = pd2Var.getDescriptionlayout();
                        wk2Var.c = 0.0f;
                        wk2Var.b = 0.0f;
                        wk2Var.a = 0;
                        i6 = -1;
                    } else {
                        if (!this.q0) {
                            if (!this.s0) {
                            }
                            wk2Var.d = pd2Var.getFactCheckLayout();
                            wk2Var.c = 0.0f;
                            wk2Var.b = 0.0f;
                            wk2Var.a = 0;
                            i6 = -1;
                        }
                        wk2Var.d = pd2Var.getDescriptionlayout();
                        wk2Var.c = 0.0f;
                        wk2Var.b = 0.0f;
                        wk2Var.a = 0;
                        i6 = -1;
                    }
                    Layout layout4 = (Layout) wk2Var.d;
                    if (layout4 == null) {
                        return i6;
                    }
                    int i9 = (int) (i7 - wk2Var.c);
                    int i10 = 0;
                    while (true) {
                        if (i10 >= layout4.getLineCount()) {
                            i10 = i6;
                            break;
                        }
                        float f3 = i8;
                        if (f3 > wk2Var.b + layout4.getLineTop(i10) && f3 < wk2Var.b + layout4.getLineBottom(i10)) {
                            break;
                        }
                        i10++;
                    }
                    if (i10 >= 0) {
                        return layout4.getOffsetForHorizontal(i10, i9) + wk2Var.a;
                    }
                    return i6;
                }
                return -1;
            }
            layout2 = pd2Var.getFactCheckLayout();
        }
        f2 = 0.0f;
        if (layout2 != null) {
        }
        return -1;
    }

    @Override // kke
    public final int l() {
        Layout layout;
        fke fkeVar = this.W;
        if (fkeVar != null && ((pd2) fkeVar).getMessageObject() != null) {
            dc7 messageObject = ((pd2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((pd2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((pd2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                xu9 xu9Var = messageObject != null ? messageObject.z2 : null;
                if (xu9Var != null) {
                    ArrayList arrayList = xu9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((ike) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((pd2) this.W).o2()) {
                layout = ((zb7) ((pd2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.C2;
                if (arrayList2 != null) {
                    layout = ((zb7) arrayList2.get(0)).e;
                }
                layout = null;
            }
            if (layout != null) {
                return layout.getLineBottom(0) - layout.getLineTop(0);
            }
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0016, code lost:
    
        if (r1.v0 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (r2.o2() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        return r2.getCaptionLayout().a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        return r2.getMessageObject().v;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        r1 = r2.getMessageObject().z2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        if (r1 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        return r1.q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
    
        return "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0035, code lost:
    
        if (r1.u0 != false) goto L24;
     */
    @Override // kke
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence r(fke fkeVar, boolean z) {
        pd2 pd2Var = (pd2) fkeVar;
        if (pd2Var == null || pd2Var.getMessageObject() == null) {
            return null;
        }
        if (z) {
            if (!this.r0) {
                if (!this.t0) {
                }
                return pd2Var.getFactCheckLayout().getText();
            }
            return pd2Var.getDescriptionlayout().getText();
        }
        if (!this.q0) {
            if (!this.s0) {
            }
            return pd2Var.getFactCheckLayout().getText();
        }
        return pd2Var.getDescriptionlayout().getText();
    }

    @Override // kke
    public void v() {
        super.v();
        fke fkeVar = this.W;
        if (fkeVar != null && ((pd2) fkeVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        fke fkeVar2 = this.W;
        if (fkeVar2 != null) {
            if (this.s0 || this.t0) {
                ((pd2) fkeVar2).B2();
            }
        }
    }
}
