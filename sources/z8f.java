// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z8f extends a9f {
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
    public z8f(z8f z8fVar, bu buVar) {
        x8f x8fVar;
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
        this.c = z8fVar.c;
        this.d = z8fVar.d;
        this.e = z8fVar.e;
        this.f = z8fVar.f;
        this.g = z8fVar.g;
        this.h = z8fVar.h;
        this.i = z8fVar.i;
        String str = z8fVar.k;
        this.k = str;
        if (str != null) {
            buVar.put(str, this);
        }
        matrix.set(z8fVar.j);
        ArrayList arrayList = z8fVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof z8f) {
                this.b.add(new z8f((z8f) obj, buVar));
            } else {
                if (obj instanceof y8f) {
                    y8f y8fVar = (y8f) obj;
                    y8f y8fVar2 = new y8f(y8fVar);
                    y8fVar2.e = 0.0f;
                    y8fVar2.g = 1.0f;
                    y8fVar2.h = 1.0f;
                    y8fVar2.i = 0.0f;
                    y8fVar2.j = 1.0f;
                    y8fVar2.k = 0.0f;
                    y8fVar2.l = Paint.Cap.BUTT;
                    y8fVar2.m = Paint.Join.MITER;
                    y8fVar2.n = 4.0f;
                    y8fVar2.d = y8fVar.d;
                    y8fVar2.e = y8fVar.e;
                    y8fVar2.g = y8fVar.g;
                    y8fVar2.f = y8fVar.f;
                    y8fVar2.c = y8fVar.c;
                    y8fVar2.h = y8fVar.h;
                    y8fVar2.i = y8fVar.i;
                    y8fVar2.j = y8fVar.j;
                    y8fVar2.k = y8fVar.k;
                    y8fVar2.l = y8fVar.l;
                    y8fVar2.m = y8fVar.m;
                    y8fVar2.n = y8fVar.n;
                    x8fVar = y8fVar2;
                } else {
                    if (!(obj instanceof x8f)) {
                        vce.b("Unknown object in the tree!");
                        throw null;
                    }
                    x8fVar = new x8f((x8f) obj);
                }
                this.b.add(x8fVar);
                Object obj2 = x8fVar.b;
                if (obj2 != null) {
                    buVar.put(obj2, x8fVar);
                }
            }
        }
    }

    @Override // a9f
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((a9f) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // a9f
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((a9f) arrayList.get(i)).b(iArr);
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

    public z8f() {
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
