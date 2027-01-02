// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z2b extends i0d {
    public final a3b a;

    public z2b(a3b a3bVar, long j, nhb nhbVar) {
        this.a = a3bVar;
        this.dialogId = j;
        this.media = nhbVar.media;
        if (kdi.a(this).document != null) {
            kdi.a(this).document.date = nhbVar.date;
        } else if (kdi.a(this).photo != null) {
            kdi.a(this).photo.date = nhbVar.date;
        }
    }
}
