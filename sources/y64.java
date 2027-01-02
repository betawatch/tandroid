// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y64 {
    public final l8f a;
    public final int[] b;

    public y64(l8f l8fVar, int... iArr) {
        if (iArr.length == 0) {
            dog.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = l8fVar;
        this.b = iArr;
    }
}
