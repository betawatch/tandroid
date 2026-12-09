// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class w8d implements Comparable {
    public final int a;
    public final s8d b;

    public w8d(int i, s8d s8dVar) {
        this.a = i;
        this.b = s8dVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((w8d) obj).a);
    }
}
