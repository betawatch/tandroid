// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class x6f implements Comparable {
    public final int a;
    public final t6f b;

    public x6f(int i, t6f t6fVar) {
        this.a = i;
        this.b = t6fVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((x6f) obj).a);
    }
}
