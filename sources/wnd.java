// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class wnd {
    public static final l94 a;
    public static final l94 b;
    public static final l94[] c;

    static {
        l94 l94Var = new l94("GET_CREDENTIAL", 1L);
        a = l94Var;
        l94 l94Var2 = new l94("CREDENTIAL_REGISTRY", 1L);
        l94 l94Var3 = new l94("CLEAR_REGISTRY", 2L);
        l94 l94Var4 = new l94("CLEAR_CREATION_OPTIONS", 1L);
        l94 l94Var5 = new l94("CLEAR_CREDENTIAL_STATE", 1L);
        l94 l94Var6 = new l94("CREATE_CREDENTIAL", 3L);
        b = l94Var6;
        c = new l94[]{l94Var, l94Var2, l94Var3, l94Var4, l94Var5, l94Var6, new l94("REGISTER_CREATION_OPTIONS", 1L), new l94("REGISTER_EXPORT", 1L), new l94("IMPORT_CREDENTIALS", 1L), new l94("SIGNAL_CREDENTIAL_STATE", 1L), new l94("CLEAR_EXPORT", 1L), new l94("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new l94("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new l94("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
