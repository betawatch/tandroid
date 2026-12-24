// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class yqc extends zqc {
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
    public yqc(yqc yqcVar, pt ptVar) {
        wqc wqcVar;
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
        this.c = yqcVar.c;
        this.d = yqcVar.d;
        this.e = yqcVar.e;
        this.f = yqcVar.f;
        this.g = yqcVar.g;
        this.h = yqcVar.h;
        this.i = yqcVar.i;
        String str = yqcVar.k;
        this.k = str;
        if (str != null) {
            ptVar.put(str, this);
        }
        matrix.set(yqcVar.j);
        ArrayList arrayList = yqcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof yqc) {
                this.b.add(new yqc((yqc) obj, ptVar));
            } else {
                if (obj instanceof xqc) {
                    xqc xqcVar = (xqc) obj;
                    xqc xqcVar2 = new xqc(xqcVar);
                    xqcVar2.e = 0.0f;
                    xqcVar2.g = 1.0f;
                    xqcVar2.h = 1.0f;
                    xqcVar2.i = 0.0f;
                    xqcVar2.j = 1.0f;
                    xqcVar2.k = 0.0f;
                    xqcVar2.l = Paint.Cap.BUTT;
                    xqcVar2.m = Paint.Join.MITER;
                    xqcVar2.n = 4.0f;
                    xqcVar2.d = xqcVar.d;
                    xqcVar2.e = xqcVar.e;
                    xqcVar2.g = xqcVar.g;
                    xqcVar2.f = xqcVar.f;
                    xqcVar2.c = xqcVar.c;
                    xqcVar2.h = xqcVar.h;
                    xqcVar2.i = xqcVar.i;
                    xqcVar2.j = xqcVar.j;
                    xqcVar2.k = xqcVar.k;
                    xqcVar2.l = xqcVar.l;
                    xqcVar2.m = xqcVar.m;
                    xqcVar2.n = xqcVar.n;
                    wqcVar = xqcVar2;
                } else {
                    if (!(obj instanceof wqc)) {
                        cub.b("Unknown object in the tree!");
                        throw null;
                    }
                    wqcVar = new wqc((wqc) obj);
                }
                this.b.add(wqcVar);
                Object obj2 = wqcVar.b;
                if (obj2 != null) {
                    ptVar.put(obj2, wqcVar);
                }
            }
        }
    }

    @Override // zqc
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((zqc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // zqc
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((zqc) arrayList.get(i)).b(iArr);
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

    public yqc() {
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
