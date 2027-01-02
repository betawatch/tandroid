// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class xze {
    public final String c;
    public int d;
    public final /* synthetic */ yze e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public xze(yze yzeVar, String str) {
        this.e = yzeVar;
        this.c = str;
        yzeVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : tm6.s(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}
