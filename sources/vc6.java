// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;

    public /* synthetic */ vc6(byte b, long j, String str) {
        this.a = b;
        this.b = str;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                long[] jArr = (long[]) xc6.j.get(str);
                if (jArr != null) {
                    jArr[1] = j;
                    break;
                }
                break;
            default:
                long[] jArr2 = (long[]) xc6.j.get(str);
                if (jArr2 != null) {
                    jArr2[0] = j;
                }
                xc6.n();
                break;
        }
    }
}
