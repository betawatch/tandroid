// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class y1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i2b b;

    public /* synthetic */ y1b(i2b i2bVar, byte b) {
        this.a = b;
        this.b = i2bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i2b i2bVar = this.b;
        switch (b) {
            case 0:
                i2bVar.m1.f();
                break;
            case 1:
                i2bVar.m1.f();
                break;
            case 2:
                i2bVar.dismiss();
                ut6.e0(i2bVar.a).j2(i2bVar.getContext(), i2bVar.L1, 1, i2bVar.E1, false, false);
                break;
            case 3:
                rd7.w1(i2bVar.a).M3("stickers", i2bVar.E1, 1, null);
                break;
            default:
                i2bVar.dismiss();
                ut6.e0(i2bVar.a).j2(i2bVar.getContext(), i2bVar.L1, 1, i2bVar.E1, false, false);
                break;
        }
    }
}
