// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vnc extends wnc {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    /* JADX WARN: Multi-variable type inference failed */
    public vnc(vnc vncVar, pt ptVar) {
        tnc tncVar;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = vncVar.c;
        this.d = vncVar.d;
        this.e = vncVar.e;
        this.f = vncVar.f;
        this.g = vncVar.g;
        this.h = vncVar.h;
        this.i = vncVar.i;
        String str = vncVar.k;
        this.k = str;
        if (str != null) {
            ptVar.put(str, this);
        }
        matrix.set(vncVar.j);
        ArrayList arrayList = vncVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof vnc) {
                this.b.add(new vnc((vnc) obj, ptVar));
            } else {
                if (obj instanceof unc) {
                    unc uncVar = (unc) obj;
                    unc uncVar2 = new unc(uncVar);
                    uncVar2.e = 0.0f;
                    uncVar2.g = 1.0f;
                    uncVar2.h = 1.0f;
                    uncVar2.i = 0.0f;
                    uncVar2.j = 1.0f;
                    uncVar2.k = 0.0f;
                    uncVar2.l = Paint.Cap.BUTT;
                    uncVar2.m = Paint.Join.MITER;
                    uncVar2.n = 4.0f;
                    uncVar2.d = uncVar.d;
                    uncVar2.e = uncVar.e;
                    uncVar2.g = uncVar.g;
                    uncVar2.f = uncVar.f;
                    uncVar2.c = uncVar.c;
                    uncVar2.h = uncVar.h;
                    uncVar2.i = uncVar.i;
                    uncVar2.j = uncVar.j;
                    uncVar2.k = uncVar.k;
                    uncVar2.l = uncVar.l;
                    uncVar2.m = uncVar.m;
                    uncVar2.n = uncVar.n;
                    tncVar = uncVar2;
                } else {
                    if (!(obj instanceof tnc)) {
                        trb.b("Unknown object in the tree!");
                        throw null;
                    }
                    tncVar = new tnc((tnc) obj);
                }
                this.b.add(tncVar);
                Object obj2 = tncVar.b;
                if (obj2 != null) {
                    ptVar.put(obj2, tncVar);
                }
            }
        }
    }

    @Override // wnc
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((wnc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // wnc
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((wnc) arrayList.get(i)).b(iArr);
            i++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    public vnc() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }
}
