// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class v4f extends x3f {
    @Override // x3f
    public final void a(l0f l0fVar, l0f l0fVar2, long j) {
        i2f i2fVar = (i2f) gdf.l(l0fVar, j);
        i2f i2fVar2 = (i2f) gdf.l(l0fVar2, j);
        int size = i2fVar.size();
        int size2 = i2fVar2.size();
        if (size > 0 && size2 > 0) {
            if (!i2fVar.zza()) {
                i2fVar = i2fVar.zza(size2 + size);
            }
            i2fVar.addAll(i2fVar2);
        }
        if (size > 0) {
            i2fVar2 = i2fVar;
        }
        gdf.d(j, l0fVar, i2fVar2);
    }

    @Override // x3f
    public final void b(long j, Object obj) {
        ((i2f) gdf.l(obj, j)).zzb();
    }
}
