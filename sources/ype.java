// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ype extends cqe {
    public int d;

    @Override // cqe
    public final int a(kqe kqeVar, eqe eqeVar, xpe xpeVar, int i, boolean z) {
        return Math.max(0, this.a - xpeVar.a(eqeVar, i));
    }

    @Override // cqe
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // cqe
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // cqe
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
