// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z67 extends oy1 {
    public final /* synthetic */ oy1 C0;
    public final /* synthetic */ boolean D0;
    public final /* synthetic */ h77 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z67(h77 h77Var, Context context, int i, ave aveVar, oy1 oy1Var, boolean z) {
        super(i, aveVar, context, false);
        this.E0 = h77Var;
        this.C0 = oy1Var;
        this.D0 = z;
    }

    @Override // oy1
    public final boolean b() {
        return this.C0.b();
    }

    @Override // oy1
    public final boolean e() {
        return this.C0.e();
    }

    @Override // oy1
    public final boolean f() {
        return (this.D0 && this.E0.x0 && this.w <= 0) ? false : true;
    }

    @Override // oy1
    public final int getFillColor() {
        return this.C0.getFillColor();
    }

    @Override // oy1
    public final boolean j() {
        return this.C0.j();
    }
}
