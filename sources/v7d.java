// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class v7d implements Comparable {
    public final int a;
    public final r7d b;

    public v7d(int i, r7d r7dVar) {
        this.a = i;
        this.b = r7dVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((v7d) obj).a);
    }
}
