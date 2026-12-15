// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vad implements Comparable {
    public final int a;
    public final rad b;

    public vad(int i, rad radVar) {
        this.a = i;
        this.b = radVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((vad) obj).a);
    }
}
