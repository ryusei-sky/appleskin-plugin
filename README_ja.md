# appleskin-plugin

<table>
	<thead>
		<tr>
			<th align="center"><a href="README.md">English</a></th>
			<th align="center">日本語</th>
		</tr>
	</thead>
</table>

Paperサーバーで [AppleSkin](https://github.com/squeek502/AppleSkin) の隠し満腹度や疲労度をクライアントと同期するプラグインです！！

## 対応環境

- Minecraft 1.21.11 ～ 26.3 (1.21.11未満はうごかないけど 要望があれば作るかも)
- Java 21+
- Paper

## なんで作った

自鯖でAppleSkinのサーバー実装を入れようと思って、なんかいいプラグインないかなーって探してたんですけど、
配布されてたAppleSkinのサーバー実装は古いチャンネルIDを使ってて、今のAppleSkinだとうまく動かなかったんですよね

しかも、ネットに転がってるAppleSkin系のプラグインがめっちゃ少なかったので、人気プラグイン作れるかも！と思って作りました

## 実装内容

- 隠し満腹度の同期
- 疲労度の同期
- 自然回復の有効・無効状態の同期（ゲームルール）

AppleSkin公式の通信仕様に合わせて同期しています

## ダウンロード

最新版は [GitHub Releases](https://github.com/ryusei-sky/appleskin-plugin/releases) からダウンロードできます

## Build

```bash
git clone https://github.com/ryusei-sky/appleskin-plugin.git
cd appleskin-plugin
mvn clean package
```
